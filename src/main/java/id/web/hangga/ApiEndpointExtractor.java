package id.web.hangga;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.*;
import java.io.File;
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

    public ApiEndpointExtractor() {
        setTitle("APK API Endpoint Extractor");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new BorderLayout());
        fileField = new JTextField();
        JButton browse = new JButton("Browse APK");
        browse.addActionListener(e -> chooseFile());
        top.add(fileField, BorderLayout.CENTER);
        top.add(browse, BorderLayout.EAST);
        add(top, BorderLayout.NORTH);

        resultArea = new JTextArea();
        resultArea.setEditable(false);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);

        statusLabel = new JLabel(" ");
        statusLabel.setHorizontalAlignment(SwingConstants.CENTER);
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
        statusLabel.setText("Please wait... processing...");

        SwingWorker<Void, String> worker = new SwingWorker<>() {
            private final StringBuilder endpoints = new StringBuilder();

            @Override
            protected Void doInBackground() {
                try {
                    publish("Initializing Jadx...");
                    JadxArgs args = new JadxArgs();
                    args.getInputFiles().add(apkFile);
                    JadxDecompiler decompiler = new JadxDecompiler(args);
                    publish("Loading APK...");
                    decompiler.load();

                    List<JavaClass> classes = decompiler.getClasses();
                    int total = classes.size();
                    publish("Total classes: " + total);

//                    Pattern pattern = Pattern.compile("https?://[\\w\\.-/]+");
                    Pattern pattern = Pattern.compile("https?://[\\w\\.-/]*api[\\w\\.-/]*");


                    int count = 0;
                    for (JavaClass cls : classes) {
                        count++;
                        publish("Processing class " + count + "/" + total + ": " + cls.getFullName());
                        String code = cls.getCode();
                        if (code != null) {
                            Matcher m = pattern.matcher(code);
                            while (m.find()) {
                                endpoints.append(m.group()).append(System.lineSeparator());
                                publish("Found endpoint in class " + cls.getFullName());
                            }
                        }
                    }

                } catch (Exception e) {
                    publish("Error: " + e.getMessage());
                }
                return null;
            }

            @Override
            protected void process(List<String> chunks) {
                for (String s : chunks) {
                    resultArea.append(s + System.lineSeparator());
                }
            }

            @Override
            protected void done() {
                statusLabel.setText("Processing finished.");
                if (endpoints.length() > 0) {
                    resultArea.append("\n=== All Endpoints ===\n");
                    resultArea.append(endpoints.toString());
                } else {
                    resultArea.append("\nNo endpoints found.");
                }
            }
        };

        worker.execute();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ApiEndpointExtractor().setVisible(true));
    }
}