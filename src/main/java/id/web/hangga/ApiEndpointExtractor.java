package id.web.hangga;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import jadx.api.JadxArgs;
import jadx.api.JadxDecompiler;
import jadx.api.JavaClass;
import com.formdev.flatlaf.FlatDarculaLaf; // Pilihan lain: FlatIntelliJLaf, FlatLightLaf

public class ApiEndpointExtractor extends JFrame {

    private final JTextField fileField;
    private final JTextArea resultArea;
    private final JLabel statusLabel;
    private final JButton browseButton;

    public ApiEndpointExtractor() {
        setTitle("APK API Endpoint Extractor");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout(5, 5));
        fileField = new JTextField();
        fileField.setEditable(false);
        browseButton = new JButton("Browse APK");
        browseButton.addActionListener(e -> chooseFile());
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        top.add(fileField, BorderLayout.CENTER);
        top.add(browseButton, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10),
            BorderFactory.createLineBorder(UIManager.getColor("Component.borderColor"))
        ));
        add(scrollPane, BorderLayout.CENTER);

        statusLabel = new JLabel("Please select an APK file to begin.");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("APK Files", "apk","xapk"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            fileField.setText(file.getAbsolutePath());
            processApk(file);
        }
    }

    private void processApk(File apkFile) {
        resultArea.setText("");
        statusLabel.setText("Please wait... Processing " + apkFile.getName() + "...");
        browseButton.setEnabled(false);

        SwingWorker<String, String> worker = new SwingWorker<>() {
            private final Set<String> foundRetrofitEndpoints = new TreeSet<>();
//            private final Set<String> foundOtherEndpoints = new TreeSet<>();
            private final Set<String> foundBaseUrls = new TreeSet<>();

            @Override
            protected String doInBackground() {
                try {
                    publish("Initializing Jadx...");
                    JadxArgs args = new JadxArgs();
                    args.getInputFiles()
                        .add(apkFile);
                    JadxDecompiler decompiler = new JadxDecompiler(args);
                    publish("Loading APK file...");
                    decompiler.load();

                    List<JavaClass> classes = decompiler.getClasses();
                    int total = classes.size();
                    publish("Total classes to process: " + total);

                    Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]*?(?i)api[^\"]*?)\"");
                    Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");
//                    Pattern generalUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");

                    int count = 0;
                    for (JavaClass cls : classes) {
                        count++;
                        publish("Processing class " + count + "/" + total + ": " + cls.getFullName());

                        String code = cls.getCode();
                        if (code != null) {
                            Matcher mApiUrl = apiUrlPattern.matcher(code);
                            while (mApiUrl.find()) {
                                String url = mApiUrl.group(1);
                                foundBaseUrls.add(url);
                            }

                            Matcher mRetro = retrofitPattern.matcher(code);
                            while (mRetro.find()) {
                                String httpMethod = mRetro.group(1);
                                String path = mRetro.group(2);
                                if (path != null && !path.isEmpty()) {
                                    String fullEndpoint = httpMethod + " " + path;
                                    foundRetrofitEndpoints.add(fullEndpoint);
                                }
                            }

                            //                            Matcher mGeneral = generalUrlPattern.matcher(code);
                            //                            while (mGeneral.find()) {
                            //                                String url = mGeneral.group(1);
                            //                                if (!isRetrofitEndpoint(url) && url.matches(".*(?i)api.*|.*(?i)v1.*|.*(?i)auth.*")) {
                            //                                    foundOtherEndpoints.add(url);
                            //                                }
                            //                            }
                        }
                    }

                    StringBuilder finalReport = new StringBuilder();
                    finalReport.append("=== Found Base URLs with 'api' ===\n");
                    if (foundBaseUrls.isEmpty()) {
                        finalReport.append("No base URLs found.\n\n");
                    } else {
                        for (String url : foundBaseUrls) {
                            finalReport.append("- ")
                                .append(url)
                                .append("\n");
                        }
                        finalReport.append("\n");
                    }

                    finalReport.append("=== Found Endpoints via Retrofit ===\n");
                    if (foundRetrofitEndpoints.isEmpty()) {
                        finalReport.append("No Retrofit endpoints found.\n\n");
                    } else {
                        for (String endpoint : foundRetrofitEndpoints) {
                            finalReport.append("- ")
                                .append(endpoint)
                                .append("\n");
                        }
                        finalReport.append("\n");
                    }

                    //                    finalReport.append("=== Found Potential Endpoints (Other Libraries) ===\n");
                    //                    if (foundOtherEndpoints.isEmpty()) {
                    //                        finalReport.append("No other potential endpoints found.\n");
                    //                    } else {
                    //                        for (String endpoint : foundOtherEndpoints) {
                    //                            finalReport.append("- ").append(endpoint).append("\n");
                    //                        }
                    //                    }

                    return finalReport.toString();

                } catch (Exception e) {
                    return "Error during processing: " + e.getMessage();
                }
            }

//            private boolean isRetrofitEndpoint(String url) {
//                for (String endpoint : foundRetrofitEndpoints) {
//                    if (endpoint.contains(url)) {
//                        return true;
//                    }
//                }
//                return false;
//            }

            @Override
            protected void process(List<String> chunks) {
                for (String s : chunks) {
                    resultArea.append(s + "\n");
                    resultArea.setCaretPosition(resultArea.getDocument()
                        .getLength());
                }
            }

            @Override
            protected void done() {
                try {
                    String result = get();
                    resultArea.append("\n" + result);
                } catch (Exception e) {
                    resultArea.append("\nError retrieving final results: " + e.getMessage());
                } finally {
                    statusLabel.setText("Processing finished.");
                    browseButton.setEnabled(true);
                }
            }
        };

        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Set look and feel ke FlatLaf
            FlatDarculaLaf.setup();

            ApiEndpointExtractor frame = new ApiEndpointExtractor();
            frame.setVisible(true);
            frame.setLocationRelativeTo(null);
        });
    }
}