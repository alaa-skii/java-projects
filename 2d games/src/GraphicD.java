import javax.swing.*;
import java.awt.*;
import java.awt.Graphics2D;
public class GraphicD {

	public static void main(String[] args) {
		
		JFrame frame=new JFrame();
		frame.setSize(600,600);
		frame.setLayout(null);
		ImageIcon image=new ImageIcon("2dBackground.jpg");
		Image image1=image.getImage().getScaledInstance(600,600,0);
		Image image2=new ImageIcon(image1).getImage();
		JPanel panel=new JPanel() {
			@Override
			public void paintComponent(Graphics g)
			{
				super.paintComponent(g);//من الاحسن فقط كتابتها
				Graphics2D g2D=(Graphics2D) g;
				g2D.drawImage(image1,0,0,null);
				g2D.setPaint(Color.green);
				g2D.setStroke(new BasicStroke(5)/*عرض الخط*/);//الخط الخارجي اي الحد هدا معنى ستراوك
				g2D.drawLine(0, 0, 600, 600);
				//g2D.fillRect(5,5,100,50);
				g2D.drawRect(250,250,100,50);
				g2D.setPaint(Color.orange);
				g2D.fillOval(10,10,100,100);//oval=بيظاوي الشكل(دائري)
		g2D.setPaint(Color.blue);
				//g2D.fillArc(150, 150, 100,100,0,180);
		g2D.drawArc(150, 150, 100,100,0,180);//رسم قوس
			g2D.setPaint(Color.red);
			int[] x= {150,200,350};
			int[] y= {300,150,300};
		g2D.drawPolygon(x,y,3);//رسم الاضلاع بين x,y and x,y[2]..
       //g2D.fillPolygon(x,y,3);//x,y,nombre de coté
		g2D.setPaint(Color.green);
		g2D.setFont(new Font("Ink Free",Font.BOLD,30));
g2D.drawString(" Good Luck",400,300);
//g2D.drawImage(image1,0,0,null);

			}
		};

		panel.setBackground(Color.black);
		panel.setBounds(0,0,600,600);
		frame.add(panel);

		
		
		frame.setVisible(true);

	}

}
