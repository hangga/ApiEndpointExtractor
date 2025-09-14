package id.web.hangga;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;
import java.util.zip.*;

import com.android.tools.build.bundletool.commands.BuildApksCommand;
//import com.android.tools.build.bundletool.model.apk.ApkBuildMode;
import com.android.tools.build.bundletool.model.exceptions.CommandExecutionException;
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

    Set<String> retrofitEndpoints = new TreeSet<>();
    Set<String> okHttpEndpoints = new TreeSet<>();
    Set<String> volleyEndpoints = new TreeSet<>();
    Set<String> ktorEndpoints = new TreeSet<>();
    Set<String> genericUrls = new TreeSet<>();

    public interface Listener {
        void onProgres(String message);
    }

    private void clearResults() {
        retrofitEndpoints.clear();
        okHttpEndpoints.clear();
        volleyEndpoints.clear();
        ktorEndpoints.clear();
        genericUrls.clear();
    }

    // === PUBLIC ENTRY POINT ===
//    public void analyze(File file, Listener listener) throws IOException {
//        clearResults();
//        if (file.getName().endsWith(".aab")) {
//            listener.onProgres("Detected AAB. Using Bundletool extraction...");
//            Path tempApks = buildUniversalApk(file, listener);
//            File universalApk = extractUniversalApk(tempApks, listener);
//            analyzeApk(universalApk, listener);
//            Files.deleteIfExists(tempApks);
//        } else if (file.getName().endsWith(".apk")) {
//            listener.onProgres("Detected APK. Using direct analysis...");
//            analyzeApk(file, listener);
//        } else {
//            listener.onProgres("⚠️ Unsupported file type: " + file.getName());
//        }
//    }

    public void analyze(File file, Listener listener) throws IOException {
        clearResults();

        boolean isAAB = file.getName().endsWith(".aab");

        if (!isAAB && file.getName().endsWith(".apk") || file.getName().endsWith(".xapk")) {
            try (ZipFile zip = new ZipFile(file)) {
                isAAB = zip.stream().anyMatch(e -> e.getName().startsWith("manifest/") && e.getName().endsWith("manifest.json"));
            }
        }

        if (isAAB) {
            listener.onProgres("Detected App Bundle. Using Bundletool extraction...");
            Path tempApks = buildUniversalApk(file, listener);
            File universalApk = extractUniversalApk(tempApks, listener);
            analyzeApk(universalApk, listener);
            Files.deleteIfExists(tempApks);
        } else if (file.getName().endsWith(".apk")) {
            listener.onProgres("Detected APK. Using direct analysis...");
            analyzeApk(file, listener);
        } else {
            listener.onProgres("⚠️ Unsupported file type: " + file.getName());
        }
    }



    // === APK ANALYSIS ===
    private void analyzeApk(File apkFile, Listener listener) throws IOException {
        Map<String, DexBackedClassDef> dexMap = loadDexClasses(apkFile, listener);
        JadxDecompiler decompiler = loadApk(apkFile);
        decompiler.load();
        List<JavaClass> classes = decompiler.getClasses();
        String mainPackage = extractMainPackage(apkFile);

        iteratingScan(classes, dexMap, mainPackage, listener);
    }

    // === UNIVERSAL APK BUILD FROM AAB ===
    private Path buildUniversalApk(File aabFile, Listener listener) throws IOException {
        listener.onProgres("Building universal APK from AAB...");
        Path tempApks = Files.createTempFile("temp", ".apks");
        try {
            BuildApksCommand command = BuildApksCommand.builder()
                .setBundlePath(aabFile.toPath())
                .setOutputFile(tempApks)
                .setApkBuildMode(BuildApksCommand.ApkBuildMode.UNIVERSAL)
                .build();
            command.execute();
        } catch (CommandExecutionException e) {
            throw new IOException("Bundletool build failed: " + e.getMessage(), e);
        }
        return tempApks;
    }

    private File extractUniversalApk(Path apksFile, Listener listener) throws IOException {
        listener.onProgres("Extracting universal APK from .apks...");
        Path tempDir = Files.createTempDirectory("apks_extract");
        try (ZipInputStream zis = new ZipInputStream(Files.newInputStream(apksFile))) {
            ZipEntry entry;
            while ((entry = zis.getNextEntry()) != null) {
                if (entry.getName().equals("universal.apk")) {
                    Path apkPath = tempDir.resolve("universal.apk");
                    Files.copy(zis, apkPath, StandardCopyOption.REPLACE_EXISTING);
                    listener.onProgres("Universal APK extracted: " + apkPath);
                    return apkPath.toFile();
                }
            }
        }
        throw new IOException("Universal APK not found in .apks");
    }

    // === DEX LOAD ===
    Map<String, DexBackedClassDef> loadDexClasses(File apkFile, Listener listener) {
        Map<String, DexBackedClassDef> dexClassMap = new HashMap<>();
        try (ZipFile zipFile = new ZipFile(apkFile)) {
            Enumeration<? extends ZipEntry> entries = zipFile.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.getName().endsWith(".dex")) {
                    try (InputStream dexStream = new BufferedInputStream(zipFile.getInputStream(entry))) {
                        DexBackedDexFile dexFile = DexBackedDexFile.fromInputStream(Opcodes.getDefault(), dexStream);
                        for (DexBackedClassDef classDef : dexFile.getClasses()) {
                            dexClassMap.put(classDef.getType(), classDef);
                        }
                    }
                }
            }
        } catch (IOException e) {
            listener.onProgres("⚠️ dexlib2 preload failed: " + e.getMessage());
        }
        return dexClassMap;
    }

    // === JADX LOAD ===
    JadxDecompiler loadApk(File apkFile) {
        JadxArgs args = new JadxArgs();
        args.getInputFiles().add(apkFile);
        return new JadxDecompiler(args);
    }

    // === CLASS ITERATION ===
    void iteratingScan(List<JavaClass> classes, Map<String, DexBackedClassDef> dexClassMap,
        String mainPackage, Listener listener) {
        int total = classes.size();
        int count = 0;
        for (JavaClass cls : classes) {
            if (!cls.getFullName().contains(mainPackage)) continue;
            count++;
            listener.onProgres("Processing class " + count + "/" + total + ": " + cls.getFullName());
            scanClass(cls, dexClassMap, retrofitEndpoints, okHttpEndpoints, volleyEndpoints, ktorEndpoints, genericUrls);
        }
    }

    void scanClass(JavaClass cls, Map<String, DexBackedClassDef> dexClassMap,
        Set<String> retrofitEndpoints, Set<String> okHttpEndpoints,
        Set<String> volleyEndpoints, Set<String> ktorEndpoints,
        Set<String> genericUrls) {
        String code = null;
        try { code = cls.getCode(); } catch (Exception ignore) {}
        if (code != null) {
            extractFromJavaCode(code, retrofitEndpoints, okHttpEndpoints, volleyEndpoints, ktorEndpoints, genericUrls);
        } else {
            extractFromDex(cls.getFullName(), dexClassMap, genericUrls);
        }
    }

    void extractFromJavaCode(String code, Set<String> retrofitEndpoints, Set<String> okHttpEndpoints,
        Set<String> volleyEndpoints, Set<String> ktorEndpoints, Set<String> genericUrls) {
        Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
        Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");
        Pattern okHttpPattern = Pattern.compile("\\.url\\(\"(https?://[^\"]+)\"\\)");
        Pattern volleyPattern = Pattern.compile("new\\s+(JsonObjectRequest|StringRequest)\\s*\\([^,]+,\\s*\"(https?://[^\"]+)\"");
        Pattern ktorPattern = Pattern.compile("client\\.(get|post|put|delete)\\(\"(https?://[^\"]+)\"\\)");

        Matcher mApiUrl = apiUrlPattern.matcher(code);
        while (mApiUrl.find()) genericUrls.add(mApiUrl.group(1) + " [jadx]");

        Matcher mRetro = retrofitPattern.matcher(code);
        while (mRetro.find()) retrofitEndpoints.add(mRetro.group(1) + " " + mRetro.group(2));

        Matcher mOk = okHttpPattern.matcher(code);
        while (mOk.find()) okHttpEndpoints.add(mOk.group(1));

        Matcher mVolley = volleyPattern.matcher(code);
        while (mVolley.find()) volleyEndpoints.add(mVolley.group(2));

        Matcher mKtor = ktorPattern.matcher(code);
        while (mKtor.find()) ktorEndpoints.add(mKtor.group(2));
    }

    void extractFromDex(String fullName, Map<String, DexBackedClassDef> dexClassMap, Set<String> genericUrls) {
        String dexKey = "L" + fullName.replace('.', '/') + ";";
        DexBackedClassDef classDef = dexClassMap.get(dexKey);
        if (classDef == null) return;
        for (Method method : classDef.getMethods()) {
            if (method.getImplementation() == null) continue;
            for (Instruction insn : method.getImplementation().getInstructions()) {
                if (insn instanceof Instruction21c insn21c) {
                    Object ref = insn21c.getReference();
                    if (ref instanceof StringReference strRef) {
                        String str = strRef.getString();
                        if (str.startsWith("http://") || str.startsWith("https://"))
                            genericUrls.add(str + " [smali]");
                    }
                }
            }
        }
    }

    // === PACKAGE EXTRACTION ===
    String getBasePackage(String fullPackage) {
        String[] parts = fullPackage.split("\\.");
        if (parts.length >= 3) return parts[0] + "." + parts[1] + "." + parts[2];
        if (parts.length == 2) return parts[0] + "." + parts[1];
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

    // === FINAL REPORT ===
    public String buildFinalReport() {
        StringBuilder sb = new StringBuilder();
        appendSection(sb, "Retrofit Endpoints", retrofitEndpoints);
        appendSection(sb, "OkHttp Endpoints", okHttpEndpoints);
        appendSection(sb, "Volley Endpoints", volleyEndpoints);
        appendSection(sb, "Ktor Endpoints", ktorEndpoints);
        appendSection(sb, "Generic URLs Found", genericUrls);
        return sb.toString();
    }

    private void appendSection(StringBuilder sb, String title, Set<String> items) {
        sb.append("\n=== ").append(title).append(" ===\n");
        if (items.isEmpty()) sb.append(" (none)\n");
        else items.forEach(ep -> sb.append("- ").append(ep).append("\n"));
    }
}
