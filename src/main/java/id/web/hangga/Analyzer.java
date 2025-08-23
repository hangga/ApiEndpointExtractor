package id.web.hangga;

import java.io.BufferedInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedClassDef;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction21c;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;

import jadx.api.JadxArgs;
import jadx.api.JadxDecompiler;
import jadx.api.JavaClass;
import net.dongliu.apk.parser.ApkFile;
import net.dongliu.apk.parser.bean.ApkMeta;

public class Analyzer {

    final Set<String> retrofitEndpoints = new TreeSet<>();
    final Set<String> okHttpEndpoints = new TreeSet<>();
    final Set<String> volleyEndpoints = new TreeSet<>();
    final Set<String> ktorEndpoints = new TreeSet<>();
    final Set<String> genericUrls = new TreeSet<>();

    interface Listener {
        void onProgres(String message);
    }

    void iteratingScan(List<JavaClass> classes, Map<String, DexBackedClassDef> dexClassMap, String mainPackage, Listener listener){
        int total = classes.size();
        int count = 0;

        for (JavaClass cls : classes) {
            if (!cls.getFullName()
                .contains(mainPackage)) {
                continue;
            }
            count++;
            listener.onProgres("Processing class " + count + "/" + total + ": " + cls.getFullName());
            scanClass(cls, dexClassMap, retrofitEndpoints, okHttpEndpoints, volleyEndpoints, ktorEndpoints, genericUrls);
        }
    }

    List<JavaClass> loadJavaClasses(File apkFile, Listener listener) {
        JadxDecompiler decompiler = loadApk(apkFile);
        listener.onProgres("Loading APK file...");
        decompiler.load();
        return decompiler.getClasses();
    }

    JadxDecompiler loadApk(File apkFile) {
        JadxArgs args = new JadxArgs();
        args.getInputFiles()
            .add(apkFile);
        return new JadxDecompiler(args);
    }

    Map<String, DexBackedClassDef> loadDexClasses(File apkFile, Listener listener) {
        Map<String, DexBackedClassDef> dexClassMap = new HashMap<>();
        try (ZipFile zipFile = new ZipFile(apkFile)) {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.getName()
                    .endsWith(".dex")) {
                    try (InputStream dexStream = new BufferedInputStream(zipFile.getInputStream(entry))) {
                        DexBackedDexFile dexFile = DexBackedDexFile.fromInputStream(Opcodes.getDefault(), dexStream);
                        for (DexBackedClassDef classDef : dexFile.getClasses()) {
                            dexClassMap.put(classDef.getType(), classDef);
                        }
                    }
                }
            }
        } catch (IOException e) {
            listener.onProgres("⚠️ Warning: dexlib2 preload failed: " + e.getMessage());
        }
        return dexClassMap;
    }

    String buildFinalReport() {
        StringBuilder finalReport = new StringBuilder();

        appendSection(finalReport, "Retrofit Endpoints", retrofitEndpoints);
        appendSection(finalReport, "OkHttp Endpoints", okHttpEndpoints);
        appendSection(finalReport, "Volley Endpoints", volleyEndpoints);
        appendSection(finalReport, "Ktor Endpoints", ktorEndpoints);
        appendSection(finalReport, "Generic URLs Found", genericUrls);

        return finalReport.toString();
    }

    private void appendSection(StringBuilder sb, String title, Set<String> items) {
        sb.append("\n=== ")
            .append(title)
            .append(" ===\n");
        if (items.isEmpty()) {
            sb.append(" (none)\n");
        } else {
            items.forEach(ep -> sb.append("- ")
                .append(ep)
                .append("\n"));
        }
    }

    void extractFromJavaCode(String code, Set<String> retrofitEndpoints, Set<String> okHttpEndpoints, Set<String> volleyEndpoints, Set<String> ktorEndpoints,
        Set<String> genericUrls) {
        Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
        Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");
        Pattern okHttpPattern = Pattern.compile("\\.url\\(\"(https?://[^\"]+)\"\\)");
        Pattern volleyPattern = Pattern.compile("new\\s+(JsonObjectRequest|StringRequest)\\s*\\([^,]+,\\s*\"(https?://[^\"]+)\"");
        Pattern ktorPattern = Pattern.compile("client\\.(get|post|put|delete)\\(\"(https?://[^\"]+)\"\\)");

        Matcher mApiUrl = apiUrlPattern.matcher(code);
        while (mApiUrl.find()) {
            genericUrls.add(mApiUrl.group(1) + "  [jadx]");
        }

        Matcher mRetro = retrofitPattern.matcher(code);
        while (mRetro.find()) {
            retrofitEndpoints.add(mRetro.group(1) + " " + mRetro.group(2));
        }

        Matcher mOk = okHttpPattern.matcher(code);
        while (mOk.find()) {
            okHttpEndpoints.add(mOk.group(1));
        }

        Matcher mVolley = volleyPattern.matcher(code);
        while (mVolley.find()) {
            volleyEndpoints.add(mVolley.group(2));
        }

        Matcher mKtor = ktorPattern.matcher(code);
        while (mKtor.find()) {
            ktorEndpoints.add(mKtor.group(2));
        }
    }

    void extractFromDex(String fullName, Map<String, DexBackedClassDef> dexClassMap, Set<String> genericUrls) {

        String dexKey = "L" + fullName.replace('.', '/') + ";";
        DexBackedClassDef classDef = dexClassMap.get(dexKey);
        if (classDef == null) {
            return;
        }

        for (Method method : classDef.getMethods()) {
            if (method.getImplementation() == null) {
                continue;
            }

            for (Instruction insn : method.getImplementation()
                .getInstructions()) {
                if (insn instanceof Instruction21c insn21c) {
                    Object ref = insn21c.getReference();
                    if (ref instanceof StringReference strRef) {
                        String str = strRef.getString();
                        if (str.startsWith("http://") || str.startsWith("https://")) {
                            genericUrls.add(str + "  [smali]");
                        }
                    }
                }
            }
        }
    }

    String getBasePackage(String fullPackage) {
        String[] parts = fullPackage.split("\\.");
        if (parts.length >= 3) {
            return parts[0] + "." + parts[1] + "." + parts[2];
        }
        if (parts.length == 2) {
            return parts[0] + "." + parts[1];
        }
        return parts[0];
    }

    String extractMainPackage(File apkFile) {
        try (ApkFile apk = new ApkFile(apkFile)) {
            ApkMeta meta = apk.getApkMeta();
            return getBasePackage(meta.getPackageName());
        } catch (Exception e) {
            return "";
        }
    }

    void scanClass(JavaClass cls, Map<String, DexBackedClassDef> dexClassMap, Set<String> retrofitEndpoints, Set<String> okHttpEndpoints,
        Set<String> volleyEndpoints, Set<String> ktorEndpoints, Set<String> genericUrls) {

        String code = null;
        try {
            code = cls.getCode();
        } catch (Exception ignore) {
            // kalau gagal decompile
        }

        if (code != null) {
            extractFromJavaCode(code, retrofitEndpoints, okHttpEndpoints, volleyEndpoints, ktorEndpoints, genericUrls);
        } else {
            extractFromDex(cls.getFullName(), dexClassMap, genericUrls);
        }
    }
}
