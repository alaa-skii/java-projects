package zzz;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.zip.DeflaterOutputStream;

public class MyPackerGUI extends JFrame {
    private JTextArea log;
    private JFileChooser fileChooser;
    private File[] selectedFiles;
    private File outputFile;

    public MyPackerGUI() {
        setTitle("MyPacker - واجهة ضغط بسيطة");
        setSize(500, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel(new FlowLayout());

        JButton chooseFilesBtn = new JButton("اختر الملفات");
        JButton chooseOutputBtn = new JButton("اختر مكان الحفظ");
        JButton packBtn = new JButton("اضغط");

        log = new JTextArea(15, 40);
        log.setEditable(false);
        JScrollPane scroll = new JScrollPane(log);

        panel.add(chooseFilesBtn);
        panel.add(chooseOutputBtn);
        panel.add(packBtn);

        add(panel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        fileChooser = new JFileChooser();
        fileChooser.setMultiSelectionEnabled(true);

        // اختيار الملفات
        chooseFilesBtn.addActionListener(e -> {
            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                selectedFiles = fileChooser.getSelectedFiles();
                log.append("✔ تم اختيار " + selectedFiles.length + " ملف(ات)\n");
            }
        });

        // اختيار مكان الحفظ
        chooseOutputBtn.addActionListener(e -> {
            if (fileChooser.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
                outputFile = fileChooser.getSelectedFile();
                log.append("✔ سيتم الحفظ في: " + outputFile.getAbsolutePath() + "\n");
            }
        });

        // زر الضغط
        packBtn.addActionListener(e -> {
            if (selectedFiles == null || selectedFiles.length == 0) {
                JOptionPane.showMessageDialog(this, "⚠ اختر الملفات أولا!");
                return;
            }
            if (outputFile == null) {
                JOptionPane.showMessageDialog(this, "⚠ اختر مكان الحفظ!");
                return;
            }
            try {
                packFiles(selectedFiles, outputFile);
                log.append("✅ تم إنشاء الأرشيف بنجاح!\n");
            } catch (Exception ex) {
                ex.printStackTrace();
                log.append("❌ خطأ: " + ex.getMessage() + "\n");
            }
        });
    }

    // دالة الضغط (نفس MyPacker لكن مهيأة للواجهة)
    private void packFiles(File[] files, File output) throws IOException {
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(output))) {
            dos.writeInt(files.length);

            for (File file : files) {
                log.append("⏳ ضغط: " + file.getName() + "\n");

                dos.writeUTF(file.getName());
                dos.writeLong(file.length());

                // ضغط الملف
                ByteArrayOutputStream bos = new ByteArrayOutputStream();
                try (DeflaterOutputStream def = new DeflaterOutputStream(bos);
                     FileInputStream fis = new FileInputStream(file)) {

                    byte[] buffer = new byte[4096];
                    int len;
                    while ((len = fis.read(buffer)) > 0) {
                        def.write(buffer, 0, len);
                    }
                }

                byte[] compressed = bos.toByteArray();
                dos.writeInt(compressed.length);
                dos.write(compressed);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MyPackerGUI().setVisible(true));
    }
}
