package id.web.hangga;

import java.awt.*;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.formdev.flatlaf.themes.FlatMacDarkLaf;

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
        //        setTitle("APK API Endpoint Extractor");
        //        setDefaultCloseOperation(EXIT_ON_CLOSE);
        //        setLayout(new BorderLayout());
        //
        //        // Top panel (browse + action buttons)
        //        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        //        top.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));
        //
        //        fileField = new JTextField(35);
        //        fileField.setEditable(false);
        //
        //        // === Main buttons ===
        //        browseButton = new JButton("Browse");
        //        browseButton.putClientProperty("JButton.buttonType", "primary");
        //        browseButton.addActionListener(e -> chooseFile());
        //
        //        clearButton  = new JButton("Clear",  UIManager.getIcon("Actions.Trash"));
        //        copyButton   = new JButton("Copy",   UIManager.getIcon("Actions.Copy"));
        //        exportButton = new JButton("Export", UIManager.getIcon("Actions.Save"));
        //        resetButton  = new JButton("Reset",  UIManager.getIcon("Actions.Refresh"));
        //        aboutButton  = new JButton("About",  UIManager.getIcon("Actions.Info"));
        //
        //
        //        exportButton.addActionListener(e -> exportToFile());
        //        resetButton.addActionListener(e -> resetApplication());
        //        aboutButton.addActionListener(e -> showAboutDialog());
        //
        //        // Add to top panel
        //        top.add(fileField);
        //        top.add(browseButton);
        //        top.add(clearButton);
        //        top.add(copyButton);
        //        top.add(exportButton);
        //        top.add(resetButton);
        //        top.add(aboutButton);
        //
        //        add(top, BorderLayout.NORTH);
        //
        //        // Main content
        //        cardLayout = new CardLayout();
        //        mainContentPanel = new JPanel(cardLayout);
        //
        //        // Initial "welcome" panel
        //        JPanel initialPanel = new JPanel(new GridBagLayout());
        //        statusLabel = new JLabel("Please select an APK file to begin.");
        //        statusLabel.setFont(statusLabel.getFont().deriveFont(Font.BOLD, 16f));
        //        initialPanel.add(statusLabel);
        //        mainContentPanel.add(initialPanel, "INITIAL");
        //
        //
        //
        //
        //        // Processing / result panel
        //        resultArea = new JTextArea();
        //        resultArea.setEditable(false);
        //        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        //        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        //
        //        // Register actions
        //        clearButton.addActionListener(e -> resultArea.setText(""));
        //        copyButton.addActionListener(e -> {
        //            StringSelection sel = new StringSelection(resultArea.getText());
        //            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(sel, null);
        //        });
        //
        //        JScrollPane scrollPane = new JScrollPane(resultArea);
        //        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        //
        //        JPanel processingPanel = new JPanel(new BorderLayout());
        //        processingPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        //        processingPanel.add(scrollPane, BorderLayout.CENTER);
        //
        //        mainContentPanel.add(processingPanel, "PROCESSING");
        //
        //        add(mainContentPanel, BorderLayout.CENTER);
        //
        //        // Show welcome view
        //        cardLayout.show(mainContentPanel, "INITIAL");
        //        setSize(960, 600);
        //        setLocationRelativeTo(null);
        setTitle("APK API Endpoint Extractor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Top panel (browse + action buttons)
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        fileField = new JTextField(35);
        fileField.setEditable(false);

        // === Main buttons ===
        browseButton = new JButton("Browse");
        browseButton.putClientProperty("JButton.buttonType", "primary");
        browseButton.addActionListener(e -> chooseFile());

        //    private final JButton clearButton;
        //    private final JButton copyButton;
        JButton exportButton = new JButton("Export", UIManager.getIcon("Actions.Save"));
        JButton resetButton = new JButton("Reset", UIManager.getIcon("Actions.Refresh"));
        JButton aboutButton = new JButton("About", UIManager.getIcon("Actions.Info"));

        exportButton.addActionListener(e -> exportToFile());
        resetButton.addActionListener(e -> resetApplication());
        aboutButton.addActionListener(e -> showAboutDialog());

        // Add to top panel
        top.add(fileField);
        top.add(browseButton);
        top.add(exportButton);
        top.add(resetButton);
        top.add(aboutButton);

        add(top, BorderLayout.NORTH);

        // Main content
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        // Initial "welcome" panel
        JPanel initialPanel = new JPanel(new GridBagLayout());
        JLabel welcomeLabel = new JLabel("Please select an APK file to begin.");
        welcomeLabel.setFont(welcomeLabel.getFont()
            .deriveFont(Font.BOLD, 16f));
        initialPanel.add(welcomeLabel);
        mainContentPanel.add(initialPanel, "INITIAL");

        // Processing / result panel
        resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        resultArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JScrollPane scrollPane = new JScrollPane(resultArea);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());

        JPanel processingPanel = new JPanel(new BorderLayout());
        processingPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        processingPanel.add(scrollPane, BorderLayout.CENTER);

        mainContentPanel.add(processingPanel, "PROCESSING");

        add(mainContentPanel, BorderLayout.CENTER);

        // === Status bar di bawah ===
        statusLabel = new JLabel("Ready.");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(statusLabel, BorderLayout.SOUTH);

        // Show welcome view
        cardLayout.show(mainContentPanel, "INITIAL");
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    // Reset to initial state
    private void resetApplication() {
        fileField.setText("");
        resultArea.setText("");
        statusLabel.setText("Please select an APK file to begin.");
        cardLayout.show(mainContentPanel, "INITIAL");
    }

    private void showAboutDialog() {
        JEditorPane ep = new JEditorPane("text/html", "<html><body style='font-family:sans-serif; font-size:12px;'>" + "<p>Apk API Endpoint Extractor</p>" +
            "<p>Built with passion by Hangga Aji Sayekti</p>" + "<p><a href='https://github.com/hangga'>https://github.com/hangga</a></p>" + "</body></html>");
        ep.setEditable(false);
        ep.setOpaque(false);

        ep.addHyperlinkListener(e -> {
            if (e.getEventType() == javax.swing.event.HyperlinkEvent.EventType.ACTIVATED) {
                try {
                    Desktop.getDesktop()
                        .browse(e.getURL()
                            .toURI());
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        });

        JOptionPane.showMessageDialog(this, ep, "About", JOptionPane.INFORMATION_MESSAGE);
    }

    // Export resultArea text to file (.txt)
    private void exportToFile() {
        if (resultArea.getText()
            .isEmpty()) {
            JOptionPane.showMessageDialog(this, "No data to export.", "Export", JOptionPane.WARNING_MESSAGE);
            return;
        }
        JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Save report");
        chooser.setSelectedFile(new File("endpoints_report.txt"));
        if (chooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(chooser.getSelectedFile()))) {
                writer.write(resultArea.getText());
                JOptionPane.showMessageDialog(this, "File exported successfully!");
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(this, "Error during export: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void chooseFile() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("APK Files", "apk", "xapk"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            fileField.setText(file.getAbsolutePath());
            cardLayout.show(mainContentPanel, "PROCESSING");
            setLocationRelativeTo(null);
            processApkFiltered(file);
        }
    }

    private String getBasePackage(String fullPackage) {
        String[] parts = fullPackage.split("\\.");
        if (parts.length >= 3) {
            return parts[0] + "." + parts[1] + "." + parts[2];
        }
        if (parts.length == 2) {
            return parts[0] + "." + parts[1];
        }
        return parts[0];
    }

    private void processApkFiltered(File apkFile) {
        resultArea.setText("");

        String banner = """
             /$$$$$$$  /$$                         /$$ /$$ /$$           /$$                 \s
            | $$__  $$|__/                        |__/| $$| $$          | $$                 \s
            | $$  \\ $$ /$$  /$$$$$$$ /$$$$$$/$$$$  /$$| $$| $$  /$$$$$$ | $$$$$$$            \s
            | $$$$$$$ | $$ /$$_____/| $$_  $$_  $$| $$| $$| $$ |____  $$| $$__  $$           \s
            | $$__  $$| $$|  $$$$$$ | $$ \\ $$ \\ $$| $$| $$| $$  /$$$$$$$| $$  \\ $$           \s
            | $$  \\ $$| $$ \\____  $$| $$ | $$ | $$| $$| $$| $$ /$$__  $$| $$  | $$           \s
            | $$$$$$$/| $$ /$$$$$$$/| $$ | $$ | $$| $$| $$| $$|  $$$$$$$| $$  | $$ /$$ /$$ /$$
            |_______/ |__/|_______/ |__/ |__/ |__/|__/|__/|__/ \\_______/|__/  |__/|__/|__/|__/
                                                                                             \s
                                                                                             \s
                                                                                             \s""";
        resultArea.setText(banner + "\n");
        statusLabel.setText("Please wait... Processing " + apkFile.getName() + "...");
        browseButton.setEnabled(false);

        SwingWorker<String, String> worker = new SwingWorker<>() {
            private final Set<String> okHttpEndpoints = new TreeSet<>();
            private final Set<String> foundRetrofitEndpoints = new TreeSet<>();
            private final Set<String> foundBaseUrls = new TreeSet<>();

            @Override
            protected String doInBackground() {
                try {
                    publish("Initializing Jadx...");
                    JadxArgs args = new JadxArgs();
                    args.getInputFiles()
                        .add(apkFile);

                    String mainPackage;
                    try (ApkFile apk = new ApkFile(apkFile)) {
                        ApkMeta meta = apk.getApkMeta();
                        mainPackage = getBasePackage(meta.getPackageName());
                        publish("Package Name: " + meta.getPackageName());
                    }

                    JadxDecompiler decompiler = new JadxDecompiler(args);
                    publish("Loading APK file...");
                    decompiler.load();

                    List<JavaClass> classes = decompiler.getClasses();

                    Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
                    Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");

                    int total = classes.size();
                    int count = 0;
                    for (JavaClass cls : classes) {
                        String fullName = cls.getFullName();
                        if (!fullName.contains(mainPackage)) {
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
                    foundBaseUrls.forEach(url -> finalReport.append("- ")
                        .append(url)
                        .append("\n"));
                    finalReport.append("\n=== Found Endpoints via Retrofit ===\n");
                    foundRetrofitEndpoints.forEach(ep -> finalReport.append("- ")
                        .append(ep)
                        .append("\n"));

                    finalReport.append("\n=== OkHttp Request URLs ===\n");
                    okHttpEndpoints.forEach(e -> finalReport.append("- ")
                        .append(e)
                        .append("\n"));

                    return finalReport.toString();

                } catch (Exception e) {
                    return "Error during processing: " + e.getMessage();
                }
            }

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
            FlatMacDarkLaf.setup();
            new ApiEndpointExtractor().setVisible(true);
        });
    }
}