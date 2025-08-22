package id.web.hangga;

/*
  Credit to:
  - https://patorjk.com/software/taag/
  - Jadx Decompiler
  - ApkParser
  - FlatLaf
  - FormDev
 */

import java.awt.*;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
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

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import com.android.tools.smali.dexlib2.Opcodes;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedClassDef;
import com.android.tools.smali.dexlib2.dexbacked.DexBackedDexFile;
import com.android.tools.smali.dexlib2.iface.Method;
import com.android.tools.smali.dexlib2.iface.instruction.Instruction;
import com.android.tools.smali.dexlib2.iface.instruction.formats.Instruction21c;
import com.android.tools.smali.dexlib2.iface.reference.StringReference;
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
        JEditorPane ep = getJEditorPane();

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

    private static JEditorPane getJEditorPane() {
        JEditorPane ep = new JEditorPane("text/html", "<html><body style='font-family:sans-serif; font-size:12px;'>" + "<p>Apk API Endpoint Extractor</p>" +
            "<p>Built with <span style='color:lime;'>selo ❤️ </span> by Hangga Aji Sayekti</p>" +
            "<p> → <a href='https://github.com/hangga'>GitHub/hangga</a></p>" +
            "<p> → <a href='https://www.linkedin.com/in/hanggaajisayekti/'>linkedin/HanggaAjiSayekti</a></p>" +
            "</body></html>");
        ep.setEditable(false);
        ep.setOpaque(false);
        return ep;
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
        chooser.setFileFilter(new FileNameExtensionFilter("APK Files", "apk", "xapk", "aab"));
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
         /$$$$$$$  /$$                         /$$ /$$ /$$           /$$
        | $$__  $$|__/                        |__/| $$| $$          | $$
        | $$  \\ $$ /$$  /$$$$$$$ /$$$$$$/$$$$  /$$| $$| $$  /$$$$$$ | $$$$$$$
        | $$$$$$$ | $$ /$$_____/| $$_  $$_  $$| $$| $$| $$ |____  $$| $$__  $$
        | $$__  $$| $$|  $$$$$$ | $$ \\ $$ \\ $$| $$| $$| $$  /$$$$$$$| $$  \\ $$
        | $$  \\ $$| $$ \\____  $$| $$ | $$ | $$| $$| $$| $$ /$$__  $$| $$  | $$
        | $$$$$$$/| $$ /$$$$$$$/| $$ | $$ | $$| $$| $$| $$|  $$$$$$$| $$  | $$ /$$ /$$ /$$
        |_______/ |__/|_______/ |__/ |__/ |__/|__/|__/|__/ \\_______/|__/  |__/|__/|__/|__/
        """;

        resultArea.setText(banner + "\n");
        statusLabel.setText("Please wait... Processing " + apkFile.getName() + "...");
        browseButton.setEnabled(false);

        SwingWorker<String, String> worker = new SwingWorker<>() {
            private final Set<String> retrofitEndpoints = new TreeSet<>();
            private final Set<String> okHttpEndpoints = new TreeSet<>();
            private final Set<String> volleyEndpoints = new TreeSet<>();
            private final Set<String> ktorEndpoints = new TreeSet<>();
            private final Set<String> genericUrls = new TreeSet<>();

            @Override
            protected String doInBackground() {
                publish("Initializing Jadx...");
                JadxArgs args = new JadxArgs();
                args.getInputFiles().add(apkFile);

                String mainPackage;
                try (ApkFile apk = new ApkFile(apkFile)) {
                    ApkMeta meta = apk.getApkMeta();
                    mainPackage = getBasePackage(meta.getPackageName());
                    publish("Package Name: " + meta.getPackageName());
                } catch (Exception e) {
                    mainPackage = "";
                }

                // === JADx Part ===
                JadxDecompiler decompiler = new JadxDecompiler(args);
                publish("Loading APK file...");
                decompiler.load();

                List<JavaClass> classes = decompiler.getClasses();

                Pattern apiUrlPattern = Pattern.compile("\"(https?://[^\"]+)\"");
                Pattern retrofitPattern = Pattern.compile("@(GET|POST|PUT|DELETE|PATCH|HEAD|OPTIONS)\\(\"([^\"]+)\"\\)");
                Pattern okHttpPattern = Pattern.compile("\\.url\\(\"(https?://[^\"]+)\"\\)");
                Pattern volleyPattern = Pattern.compile("new\\s+(JsonObjectRequest|StringRequest)\\s*\\([^,]+,\\s*\"(https?://[^\"]+)\"");
                Pattern ktorPattern = Pattern.compile("client\\.(get|post|put|delete)\\(\"(https?://[^\"]+)\"\\)");

                int total = classes.size();
                int count = 0;

                // === Prepare dexlib2 for fallback ===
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
                    publish("⚠️ Warning: dexlib2 preload failed: " + e.getMessage());
                }

                for (JavaClass cls : classes) {
                    String fullName = cls.getFullName();
                    if (!fullName.contains(mainPackage)) continue;

                    count++;
                    publish("Processing class " + count + "/" + total + ": " + fullName);

                    String code = null;
                    try {
                        code = cls.getCode();
                    } catch (Exception ignore) {
                        // kalau gagal decompile, code akan null
                    }

                    if (code != null) {
                        // scan via regex di decompiled Java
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
                    } else {
                        // === Fallback ke dexlib2 untuk class ini ===
                        String dexKey = "L" + fullName.replace('.', '/') + ";";
                        DexBackedClassDef classDef = dexClassMap.get(dexKey);
                        if (classDef != null) {
                            for (Method method : classDef.getMethods()) {
                                if (method.getImplementation() == null) continue;

                                for (Instruction insn : method.getImplementation().getInstructions()) {
                                    if (insn instanceof Instruction21c) {
                                        Object ref = ((Instruction21c) insn).getReference();
                                        if (ref instanceof StringReference) {
                                            String str = ((StringReference) ref).getString();
                                            if (str.startsWith("http://") || str.startsWith("https://")) {
                                                genericUrls.add(str + "  [smali]");
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // === Final Report ===
                StringBuilder finalReport = new StringBuilder();
                finalReport.append("\n=== Retrofit Endpoints ===\n");
                if (retrofitEndpoints.isEmpty()) {
                    finalReport.append(" (none)\n");
                }
                retrofitEndpoints.forEach(ep -> finalReport.append("- ").append(ep).append("\n"));

                finalReport.append("\n=== OkHttp Endpoints ===\n");
                if (okHttpEndpoints.isEmpty()) {
                    finalReport.append(" (none)\n");
                }
                okHttpEndpoints.forEach(ep -> finalReport.append("- ").append(ep).append("\n"));

                finalReport.append("\n=== Volley Endpoints ===\n");
                if (volleyEndpoints.isEmpty()) {
                    finalReport.append(" (none)\n");
                }
                volleyEndpoints.forEach(ep -> finalReport.append("- ").append(ep).append("\n"));

                finalReport.append("\n=== Ktor Endpoints ===\n");
                if (ktorEndpoints.isEmpty()) {
                    finalReport.append(" (none)\n");
                }
                ktorEndpoints.forEach(ep -> finalReport.append("- ").append(ep).append("\n"));

                finalReport.append("\n=== Generic URLs Found ===\n");
                if (genericUrls.isEmpty()) {
                    finalReport.append(" (none)\n");
                }
                genericUrls.forEach(url -> finalReport.append("- ").append(url).append("\n"));

                return finalReport.toString();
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
            FlatMacDarkLaf.setup();
            new ApiEndpointExtractor().setVisible(true);
        });
    }
}