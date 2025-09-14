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
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import jadx.api.JavaClass;

public class ApiEndpointExtractor extends JFrame {

    private JTextField fileField;
    private JTextArea resultArea;
    private JLabel statusLabel;
    private JButton browseButton;
    private JButton exportButton;
    private JButton resetButton;
    private JButton aboutButton;
    private JPanel mainContentPanel;
    private CardLayout cardLayout;
    Analyzer analyzer = new Analyzer();

    public ApiEndpointExtractor() {
        setTitle("APK API Endpoint Extractor");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        initUIComponents();     // buat komponen
        initActions();          // bind event listener
        initLayout();           // tata layout

        // default state
        cardLayout.show(mainContentPanel, "INITIAL");
        setSize(800, 600);
        setLocationRelativeTo(null);
    }

    private void initLayout() {
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        top.setBorder(BorderFactory.createEmptyBorder(8, 12, 8, 12));

        top.add(fileField);
        top.add(browseButton);
        top.add(exportButton);
        top.add(resetButton);
        top.add(aboutButton);

        add(top, BorderLayout.NORTH);
        add(mainContentPanel, BorderLayout.CENTER);
        add(statusLabel, BorderLayout.SOUTH);
    }

    private void initUIComponents() {
        // top panel
        fileField = new JTextField(35);
        fileField.setEditable(false);

        browseButton = new JButton("Browse");
        browseButton.putClientProperty("JButton.buttonType", "primary");

        exportButton = new JButton("Export", UIManager.getIcon("Actions.Save"));
        resetButton = new JButton("Reset", UIManager.getIcon("Actions.Refresh"));
        aboutButton = new JButton("About", UIManager.getIcon("Actions.Info"));

        // simpan sebagai property kalau perlu diakses global
        exportButton.setName("exportButton");
        resetButton.setName("resetButton");
        aboutButton.setName("aboutButton");

        // card layout panel
        cardLayout = new CardLayout();
        mainContentPanel = new JPanel(cardLayout);

        JPanel initialPanel = new JPanel(new GridBagLayout());
        JLabel welcomeLabel = new JLabel("Please select an APK file to begin.");
        welcomeLabel.setFont(welcomeLabel.getFont()
            .deriveFont(Font.BOLD, 16f));
        initialPanel.add(welcomeLabel);
        mainContentPanel.add(initialPanel, "INITIAL");

        // processing panel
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

        // status bar
        statusLabel = new JLabel("Ready.");
        statusLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
    }

    private void initActions() {
        browseButton.addActionListener(e -> chooseFile());
        exportButton.addActionListener(e -> exportToFile());
        resetButton.addActionListener(e -> resetApplication());
        aboutButton.addActionListener(e -> showAboutDialog());
    }

    // Reset to initial state
    private void resetApplication() {
        fileField.setText("");
        resultArea.setText("");
        statusLabel.setText("Please select an APK file to begin.");
        cardLayout.show(mainContentPanel, "INITIAL");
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

    private String getBanner() {
        return """
             /$$$$$$$  /$$                         /$$ /$$ /$$           /$$
            | $$__  $$|__/                        |__/| $$| $$          | $$
            | $$  \\ $$ /$$  /$$$$$$$ /$$$$$$/$$$$  /$$| $$| $$  /$$$$$$ | $$$$$$$
            | $$$$$$$ | $$ /$$_____/| $$_  $$_  $$| $$| $$| $$ |____  $$| $$__  $$
            | $$__  $$| $$|  $$$$$$ | $$ \\ $$ \\ $$| $$| $$| $$  /$$$$$$$| $$  \\ $$
            | $$  \\ $$| $$ \\____  $$| $$ | $$ | $$| $$| $$| $$ /$$__  $$| $$  | $$
            | $$$$$$$/| $$ /$$$$$$$/| $$ | $$ | $$| $$| $$| $$|  $$$$$$$| $$  | $$ /$$ /$$ /$$
            |_______/ |__/|_______/ |__/ |__/ |__/|__/|__/|__/ \\_______/|__/  |__/|__/|__/|__/
            """;
    }

    private void processApkFiltered(File apkFile) {
        resultArea.setText("");

        resultArea.setText(getBanner() + "\n");
        statusLabel.setText("Please wait... Processing " + apkFile.getName() + "...");
        browseButton.setEnabled(false);

        SwingWorker<String, String> worker = new SwingWorker<>() {
            @Override
            protected String doInBackground() {
                publish("Initializing Jadx...");
                String mainPackage = analyzer.extractMainPackage(apkFile);
                publish("Package Name: " + mainPackage);

                try {
                    analyzer.analyze(apkFile, this::publish);
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
                //                List<JavaClass> javaClasses = analyzer.loadJavaClasses(apkFile, this::publish);

//                analyzer.iteratingScan(javaClasses, analyzer.loadDexClasses(apkFile, this::publish), mainPackage, this::publish);
                return analyzer.buildFinalReport();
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

    private static JEditorPane getJEditorPane() {
        JEditorPane ep = new JEditorPane("text/html", "<html><body style='font-family:sans-serif; font-size:12px;'>" + "<p>Apk API Endpoint Extractor</p>" +
            "<p>Built with <span style='color:lime;'>selo ❤️ </span> by Hangga Aji Sayekti</p>" +
            "<p> → <a href='https://github.com/hangga'>GitHub/hangga</a></p>" +
            "<p> → <a href='https://www.linkedin.com/in/hanggaajisayekti/'>linkedin/HanggaAjiSayekti</a></p>" + "</body></html>");
        ep.setEditable(false);
        ep.setOpaque(false);
        return ep;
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

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatMacDarkLaf.setup();
            new ApiEndpointExtractor().setVisible(true);
        });
    }
}