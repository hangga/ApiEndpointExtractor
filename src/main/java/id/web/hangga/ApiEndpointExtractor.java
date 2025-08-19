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

public class ApiEndpointExtractor extends JFrame {

    private JTextField fileField;
    private JTextArea resultArea;
    private JLabel statusLabel;
    private JButton browseButton;

    public ApiEndpointExtractor() {
        setTitle("APK API Endpoint Extractor");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top Panel
        JPanel top = new JPanel(new BorderLayout(5, 5));
        fileField = new JTextField();
        fileField.setEditable(false);
        browseButton = new JButton("Browse APK");
        browseButton.addActionListener(e -> chooseFile());
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        top.add(fileField, BorderLayout.CENTER);
        top.add(browseButton, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Center Panel with Scrollable Text Area
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 10, 5, 10),
            BorderFactory.createLineBorder(Color.GRAY)
        ));
        add(scrollPane, BorderLayout.CENTER);

        // Bottom Panel for Status
        statusLabel = new JLabel("Please select an APK file to begin.");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("APK Files", "apk"));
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

        SwingWorker<String, String> worker = new SwingWorker<String, String>() {
            private final Set<String> foundBaseUrls = new HashSet<>();
            private final Set<String> foundEndpoints = new TreeSet<>(); // Use TreeSet for sorted output

            @Override
            protected String doInBackground() {
                try {
                    publish("Initializing Jadx...");
                    JadxArgs args = new JadxArgs();
                    args.getInputFiles().add(apkFile);
                    JadxDecompiler decompiler = new JadxDecompiler(args);
                    publish("Loading APK file...");
                    decompiler.load();

                    List<JavaClass> classes = decompiler.getClasses();
                    int total = classes.size();
                    publish("Total classes to process: " + total);

                    // Refined regex for HTTP URLs in string literals
                    Pattern generalUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
                    // Regex for Retrofit annotations (more general)
                    Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");
                    // Regex for common networking library calls (e.g., OkHttp, Volley)
                    Pattern networkCallPattern = Pattern.compile("new Request\\.Builder\\(\\)\\.url\\(\"([^\"]+)\"\\)");

                    int count = 0;
                    for (JavaClass cls : classes) {
                        count++;
                        publish("Processing class " + count + "/" + total + ": " + cls.getFullName());

                        String code = cls.getCode();
                        if (code != null) {
                            // Find URLs from general string literals
                            Matcher mGeneral = generalUrlPattern.matcher(code);
                            while (mGeneral.find()) {
                                String url = mGeneral.group(1);
                                if (url.contains("/")) {
                                    // Heuristic: consider it a base URL if it's not just a domain
                                    foundBaseUrls.add(url);
                                    publish("Found potential base URL: " + url);
                                }
                            }

                            // Find Retrofit annotations
                            Matcher mRetro = retrofitPattern.matcher(code);
                            while (mRetro.find()) {
                                String httpMethod = mRetro.group(1);
                                String path = mRetro.group(2);
                                if (path != null && !path.isEmpty()) {
                                    String fullEndpoint = httpMethod + " " + path;
                                    foundEndpoints.add(fullEndpoint);
                                    publish("Found Retrofit endpoint: " + fullEndpoint);
                                }
                            }

                            // Find URLs in generic network library calls
                            Matcher mNetwork = networkCallPattern.matcher(code);
                            while (mNetwork.find()) {
                                String url = mNetwork.group(1);
                                if (url != null && !url.isEmpty()) {
                                    foundEndpoints.add("NETWORK CALL " + url);
                                    publish("Found generic network call: " + url);
                                }
                            }
                        }
                    }

                    // Append endpoints to base URLs for a more complete picture
                    StringBuilder finalReport = new StringBuilder();
                    finalReport.append("=== Found Base URLs ===\n");
                    if (foundBaseUrls.isEmpty()) {
                        finalReport.append("No base URLs found.\n\n");
                    } else {
                        for (String url : foundBaseUrls) {
                            finalReport.append("- ").append(url).append("\n");
                        }
                        finalReport.append("\n");
                    }

                    finalReport.append("=== Found Endpoints ===\n");
                    if (foundEndpoints.isEmpty()) {
                        finalReport.append("No endpoints found.\n");
                    } else {
                        for (String endpoint : foundEndpoints) {
                            finalReport.append("- ").append(endpoint).append("\n");
                        }
                    }

                    return finalReport.toString();

                } catch (Exception e) {
                    return "Error: " + e.getMessage();
                }
            }

            @Override
            protected void process(List<String> chunks) {
                for (String s : chunks) {
                    resultArea.append(s + "\n");
                    resultArea.setCaretPosition(resultArea.getDocument().getLength()); // Auto-scroll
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
            ApiEndpointExtractor frame = new ApiEndpointExtractor();
            frame.setVisible(true);
            frame.setLocationRelativeTo(null);
        });
    }
}