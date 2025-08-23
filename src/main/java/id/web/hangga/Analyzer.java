package id.web.hangga;

import java.io.*;
import java.nio.file.*;
import java.util.*;
import java.util.regex.*;

public class Analyzer {

    // ==== PUBLIC ENTRY POINT ====
    public String analyzeApk(File apkFile) {
        try {
            // 1. Decompile APK with JADX
            File decompiledDir = decompileWithJadx(apkFile);

            // 2. Extract endpoints
            Map<String, Set<String>> endpoints = extractEndpoints(decompiledDir);

            // 3. Build final report
            return buildFinalReport(
                endpoints.get("retrofit"),
                endpoints.get("okhttp"),
                endpoints.get("volley"),
                endpoints.get("ktor"),
                endpoints.get("generic")
            );

        } catch (Exception e) {
            return "❌ Error during analysis: " + e.getMessage();
        }
    }

    // ==== STEP 1: Decompile APK ====
    private File decompileWithJadx(File apkFile) throws IOException, InterruptedException {
        File outputDir = new File("decompiled_" + apkFile.getName().replace(".apk", ""));
        if (!outputDir.exists()) outputDir.mkdirs();

        ProcessBuilder pb = new ProcessBuilder(
            "jadx", "-d", outputDir.getAbsolutePath(), apkFile.getAbsolutePath()
        );
        pb.redirectErrorStream(true);

        Process process = pb.start();

        try (BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println("[JADX] " + line);
            }
        }

        int exitCode = process.waitFor();
        if (exitCode != 0) throw new RuntimeException("jadx failed with code " + exitCode);

        return outputDir;
    }

    // ==== STEP 2: Extract endpoints ====
    private Map<String, Set<String>> extractEndpoints(File decompiledDir) throws IOException {
        Set<String> retrofitEndpoints = new HashSet<>();
        Set<String> okHttpEndpoints = new HashSet<>();
        Set<String> volleyEndpoints = new HashSet<>();
        Set<String> ktorEndpoints = new HashSet<>();
        Set<String> genericUrls = new HashSet<>();

        Files.walk(decompiledDir.toPath())
            .filter(Files::isRegularFile)
            .filter(path -> path.toString().endsWith(".java"))
            .forEach(path -> {
                try {
                    String code = Files.readString(path);

                    retrofitEndpoints.addAll(extractRetrofitEndpoints(code));
                    okHttpEndpoints.addAll(extractOkHttpEndpoints(code));
                    volleyEndpoints.addAll(extractVolleyEndpoints(code));
                    ktorEndpoints.addAll(extractKtorEndpoints(code));
                    genericUrls.addAll(extractGenericUrls(code));

                } catch (IOException e) {
                    e.printStackTrace();
                }
            });

        Map<String, Set<String>> results = new HashMap<>();
        results.put("retrofit", retrofitEndpoints);
        results.put("okhttp", okHttpEndpoints);
        results.put("volley", volleyEndpoints);
        results.put("ktor", ktorEndpoints);
        results.put("generic", genericUrls);

        return results;
    }

    // ==== STEP 3: Regex-based extractors ====
    private Set<String> extractRetrofitEndpoints(String code) {
        return findByRegex(code, "@GET\\(\"(.*?)\"\\)|@POST\\(\"(.*?)\"\\)");
    }

    private Set<String> extractOkHttpEndpoints(String code) {
        return findByRegex(code, "Request\\.Builder\\(\\).*url\\(\"(.*?)\"\\)");
    }

    private Set<String> extractVolleyEndpoints(String code) {
        return findByRegex(code, "StringRequest\\(.*?\"(https?://.*?)\"");
    }

    private Set<String> extractKtorEndpoints(String code) {
        return findByRegex(code, "client\\.get\\(\"(.*?)\"\\)|client\\.post\\(\"(.*?)\"\\)");
    }

    private Set<String> extractGenericUrls(String code) {
        return findByRegex(code, "\"(https?://[a-zA-Z0-9._:/?=&-]+)\"");
    }

    // ==== Helper for regex search ====
    private Set<String> findByRegex(String text, String regex) {
        Set<String> results = new HashSet<>();
        Matcher m = Pattern.compile(regex).matcher(text);
        while (m.find()) {
            for (int i = 1; i <= m.groupCount(); i++) {
                if (m.group(i) != null) {
                    results.add(m.group(i));
                }
            }
        }
        return results;
    }

    // ==== STEP 4: Build final report ====
    private String buildFinalReport(
        Set<String> retrofitEndpoints,
        Set<String> okHttpEndpoints,
        Set<String> volleyEndpoints,
        Set<String> ktorEndpoints,
        Set<String> genericUrls
    ) {
        StringBuilder finalReport = new StringBuilder();

        appendSection(finalReport, "Retrofit Endpoints", retrofitEndpoints);
        appendSection(finalReport, "OkHttp Endpoints", okHttpEndpoints);
        appendSection(finalReport, "Volley Endpoints", volleyEndpoints);
        appendSection(finalReport, "Ktor Endpoints", ktorEndpoints);
        appendSection(finalReport, "Generic URLs Found", genericUrls);

        return finalReport.toString();
    }

    private void appendSection(StringBuilder sb, String title, Set<String> items) {
        sb.append("\n=== ").append(title).append(" ===\n");
        if (items.isEmpty()) {
            sb.append(" (none)\n");
        } else {
            items.forEach(ep -> sb.append("- ").append(ep).append("\n"));
        }
    }
}
