package zzz;
import java.io.*;
import java.util.zip.InflaterInputStream;

public class MyUnpacker {
    public static void unpack(String archive, String destDir) throws IOException {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(archive))) {
            int count = dis.readInt(); // عدد الملفات

            for (int i = 0; i < count; i++) {
                String name = dis.readUTF();   // اسم الملف
                long originalSize = dis.readLong(); // الحجم الأصلي
                int compressedSize = dis.readInt(); // حجم البيانات المضغوطة

                // نقرأ البيانات المضغوطة كـ byte[]
                byte[] compressed = new byte[compressedSize];
                dis.readFully(compressed);

                File outFile = new File(destDir, name);
                outFile.getParentFile().mkdirs();

                // نفك الضغط من البايتات المضغوطة
                try (FileOutputStream fos = new FileOutputStream(outFile);
                     InflaterInputStream inf = new InflaterInputStream(new ByteArrayInputStream(compressed))) {

                    byte[] buffer = new byte[4096];
                    int len;
                    long written = 0;
                    while ((len = inf.read(buffer)) > 0 && written < originalSize) {
                        fos.write(buffer, 0, len);
                        written += len;
                    }
                }

                System.out.println("✅ تم استخراج: " + name);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        unpack("archive.mypack", "output"); // فك الأرشيف في مجلد output
        System.out.println("✅ تم فك الأرشيف بنجاح!");
    }
}
