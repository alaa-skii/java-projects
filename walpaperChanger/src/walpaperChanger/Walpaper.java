package walpaperChanger;
import javax.swing.*;
import java.awt.*;

public class Walpaper {
public Walpaper() {
	ImageIcon imageIc=new ImageIcon(getClass().getResource("/1330845.png"));
	Image image=imageIc.getImage().getScaledInstance(1800,1000,0);
    // إنشاء نافذة بدون إطار
    JWindow window = new JWindow();
    window.setSize(1800, 1000);
    window.setLocationRelativeTo(null); // تظهر في وسط الشاشة

    // شفافية كاملة
    window.setBackground(new Color(0, 0, 0, 0));//rgba

    // لوحة للرسم
    JPanel panel = new JPanel() {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            // جعل اللوحة شفافة
            Graphics2D g2d = (Graphics2D) g;
            g2d.setComposite(AlphaComposite.SrcOver.derive(1f));

            // رسم بعض الأشكال
          //  g2d.setColor(Color.RED);
           // g2d.fillOval(100, 100, 100, 100); // دائرة حمراء

//            g2d.setColor(Color.BLUE);
//                g2d.fillRect(300, 200, 150, 100); // مربع أزرق

//              g2d.setColor(Color.GREEN);
//            g2d.fillRoundRect(500, 100, 120, 80, 30, 30); // مستطيل مستدير أخضر
      g2d.drawImage(image,100,100,null);
        }
    };

    panel.setOpaque(false); // مهمة لجعل الخلفية شفافة
    window.add(panel);

    window.setVisible(true);

    // مثال تحريك الشكل الأحمر يميناً
    new Thread(() -> {
        int x = 100;
        while (true) {
            x += 1;
            panel.repaint();
            try {
                Thread.sleep(10);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }).start();
}
	
	

	    public static void main(String[] args) {
	    new Walpaper();	
	    	
	    }
	}



