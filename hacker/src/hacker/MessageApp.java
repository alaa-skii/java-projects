package hacker;

import java.awt.*;

public class MessageApp {
    public static void main(String[] args) {
        try {
            String content = "📢 مرحبًا بك يا علاء! هذه رسالة من تطبيقك.";

            if (SystemTray.isSupported()) {
                SystemTray tray = SystemTray.getSystemTray();
                TrayIcon trayIcon = new TrayIcon(Toolkit.getDefaultToolkit().createImage(""), "رسالة");
                trayIcon.setImageAutoSize(true);
                trayIcon.setToolTip("تنبيه جديد");
                tray.add(trayIcon);

                trayIcon.displayMessage("📩 رسالة", content, TrayIcon.MessageType.INFO);
            } else {
                System.out.println("❌ جهازك لا يدعم SystemTray.");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
