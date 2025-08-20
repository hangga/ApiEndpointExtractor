package id.web.hangga;

import java.awt.*;
import java.io.File;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.formdev.flatlaf.FlatDarculaLaf;

import jadx.api.JadxArgs;
import jadx.api.JadxDecompiler;
import jadx.api.JavaClass;
import net.dongliu.apk.parser.ApkFile;
import net.dongliu.apk.parser.bean.ApkMeta;

public class ApiEndpointExtractor extends JFrame {

    private final JTextField fileField;
    private final JTextArea resultArea;
    private final JLabel statusLabel;
    private final JButton browseButton;

    private final JPanel mainContentPanel;
    private final CardLayout cardLayout;

    public ApiEndpointExtractor() {
        setTitle("APK API Endpoint Extractor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel for file selection
        JPanel top = new JPanel(new BorderLayout(5, 5));
        fileField = new JTextField();
        fileField.setEditable(false);
        browseButton = new JButton("Browse APK");
        browseButton.addActionListener(e -> chooseFile());
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 5, 10));
        top.add(fileField, BorderLayout.CENTER);
        top.add(browseButton, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        // Main content area managed by CardLayout
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        // Card 1: Initial state, a simple panel to hold the status label
        JPanel initialPanel = new JPanel(new GridBagLayout());
        statusLabel = new JLabel("Please select an APK file to begin.");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
        initialPanel.add(statusLabel);
        mainContentPanel.add(initialPanel, "INITIAL");

        // Card 2: Processing state, contains the JTextArea
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        resultArea.setBackground(new Color(0, 30, 0));  // dark green
        resultArea.setForeground(new Color(0, 255, 0)); // neon green
        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setPreferredSize(new Dimension(800, 500)); // Set a preferred size for this card
        scrollPane.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10),
            BorderFactory.createLineBorder(UIManager.getColor("Component.borderColor"))));
        mainContentPanel.add(scrollPane, "PROCESSING");

        add(mainContentPanel, BorderLayout.CENTER);

        // Initial setup: show the first card and pack the frame
        cardLayout.show(mainContentPanel, "INITIAL");
        pack(); // Adjust frame size to fit the initial content
        setLocationRelativeTo(null); // Center the frame on the screen
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("APK Files", "apk", "xapk"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            fileField.setText(file.getAbsolutePath());

            // Switch to the processing view
            cardLayout.show(mainContentPanel, "PROCESSING");
            setSize(new Dimension(800, 600)); // Manually set a larger size for the processing view
            setLocationRelativeTo(null); // Recenter the frame

            processApkFiltered(file);
        }
    }


    private String getBasePackage(String fullPackage) {
        String[] parts = fullPackage.split("\\.");
        if (parts.length >= 3) {
            // Ambil 3 segmen pertama
            return parts[0] + "." + parts[1] + "." + parts[2];
        } else if (parts.length >= 2) {
            // Ambil 2 segmen pertama
            return parts[0] + "." + parts[1];
        } else {
            // Kalau cuma 1 segmen, kembalikan apa adanya
            return parts[0];
        }
    }


    private void processApkFiltered(File apkFile) {
        resultArea.setText("");
        statusLabel.setText("Please wait... Processing " + apkFile.getName() + "...");
        browseButton.setEnabled(false);

        SwingWorker<String, String> worker = new SwingWorker<>() {

            private final Set<String> okHttpEndpoints = new TreeSet<>();
            private final Set<String> foundRetrofitEndpoints = new TreeSet<>();
            private final Set<String> foundBaseUrls = new TreeSet<>();
            private String mainPackage = "";

            @Override
            protected String doInBackground() {
                try {
                    publish("Initializing Jadx...");
                    JadxArgs args = new JadxArgs();
                    args.getInputFiles().add(apkFile);

                    try (ApkFile apk = new ApkFile(apkFile)) {
                        ApkMeta meta = apk.getApkMeta();
                        mainPackage = getBasePackage(meta.getPackageName());
                        publish("Package Name: " + meta.getPackageName());
                    }

                    JadxDecompiler decompiler = new JadxDecompiler(args);

                    publish("Loading APK file...");
                    decompiler.load();


                    List<JavaClass> classes = decompiler.getClasses();

                    // ----------------------------------------------------------
                    // 1) detect root package automatically (3 segments)
                    Map<String, Integer> prefixCounter = new HashMap<>();
                    String rootPrefix = prefixCounter.entrySet()
                        .stream()
                        .max(Comparator.comparingInt(Map.Entry::getValue))
                        .map(Map.Entry::getKey)
                        .orElse("");
//                    publish("Detected root package: " + rootPrefix);
                    // ----------------------------------------------------------

                    Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
                    Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");

                    int total = classes.size();
                    int count = 0;
                    for (JavaClass cls : classes) {
                        String fullName = cls.getFullName();

                        if (!rootPrefix.isEmpty() && !fullName.startsWith(rootPrefix)) {
                            continue;
                        }

                        if (!fullName.contains(mainPackage)){
                            continue;
                        }

                        count++;
                        publish("Processing class " + count + "/" + total + ": " + fullName);

                        String code = cls.getCode();
                        if (code != null) {
                            Matcher mApiUrl = apiUrlPattern.matcher(code);
                            while (mApiUrl.find()) {
                                foundBaseUrls.add(mApiUrl.group(1));
                            }

                            Matcher mRetro = retrofitPattern.matcher(code);
                            while (mRetro.find()) {
                                foundRetrofitEndpoints.add(mRetro.group(1) + " " + mRetro.group(2));
                            }
                        }
                    }

                    StringBuilder finalReport = new StringBuilder();
                    finalReport.append("=== Found Base URLs ===\n");
                    if (foundBaseUrls.isEmpty()) {
                        finalReport.append("No base URLs found.\n\n");
                    } else {
                        foundBaseUrls.forEach(url -> finalReport.append("- ").append(url).append("\n"));
                        finalReport.append("\n");
                    }

                    finalReport.append("=== Found Endpoints via Retrofit ===\n");
                    if (foundRetrofitEndpoints.isEmpty()) {
                        finalReport.append("No Retrofit endpoints found.\n\n");
                    } else {
                        foundRetrofitEndpoints.forEach(ep -> finalReport.append("- ").append(ep).append("\n"));
                        finalReport.append("\n");
                    }

                    finalReport.append("=== OkHttp Request URLs ===\n");
                    if (okHttpEndpoints.isEmpty()) {
                        finalReport.append("No OkHttp endpoints found.\n\n");
                    } else {
                        okHttpEndpoints.forEach(e -> finalReport.append("- ").append(e).append("\n"));
                        finalReport.append("\n");
                    }

                    return finalReport.toString();

                } catch (Exception e) {
                    return "Error during processing: " + e.getMessage();
                }
            }

            @Override
            protected void process(List<String> chunks) {
                for (String s : chunks) {
                    resultArea.append(s + "\n");
                    resultArea.setCaretPosition(resultArea.getDocument().getLength());
                }
            }

            @Override
            protected void done() {
                try {
                    resultArea.append("\n" + get());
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
        });
    }
}