package paint_app;
import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import java.util.*;
public class PaintApp {
	ArrayList<Point>points=new ArrayList<>();
	Color c=Color.red;
public PaintApp()
{
	JFrame frame=new JFrame();
	frame.setSize(new Dimension(1920,1080));
	frame.setLayout(null);
	frame.setTitle("paint");

	JMenuBar bar=new JMenuBar();
	frame.setJMenuBar(bar);
	JMenu file=new JMenu("file");
	JMenu color=new JMenu("color");
	JMenu help=new JMenu("help");
	bar.add(file);
	bar.add(color);
	bar.add(help);
	JMenuItem pen=new JMenuItem("pen");
	color.add(pen);
	pen.addActionListener(e->{
		JColorChooser chose=new JColorChooser();
		Color couleur=chose.showDialog(frame,"chose color of the pen",Color.red );
		c=couleur;
		
	});
	
	JPanel panel=new JPanel()
			{
		@Override
		public void paintComponent(Graphics g)
		{
			super.paintComponent(g);
			Graphics2D g2d=(Graphics2D)g;
			for(int i=1;i<points.size();i++)
			{
			Point p1=points.get(i-1);
					Point p2=points.get(i);
					g2d.setPaint(Color.red);
					if (p1 != null && p2 != null) { // تأكد أنهما ليسا null
			            g2d.setPaint(c);
			            g2d.drawLine(p1.x, p1.y, p2.x, p2.y);
			        }
		
			}
		}
			};
	panel.setBounds(50,50,1800,900);
	panel.setBackground(Color.BLACK);
	panel.addMouseMotionListener(new MouseMotionAdapter()
			{
		@Override
		public void mouseDragged(MouseEvent m)
		{
		//	System.out.println(m.getX()+" , "+m.getY());
			points.add(m.getPoint());//e.getPoint()=>e.getX()+e.getY() method en MouseMotionListener
			panel.repaint();
		}
		
			});
	panel.addMouseListener(new MouseAdapter() {
		@Override
		public void mouseReleased(MouseEvent e)
		{
			System.out.println("releazed");
			points.add(null);
		}
	});
	
	
	
	
	frame.add(panel);
	frame.setVisible(true);
}
	
	public static void main(String[] args) {
	new PaintApp();
	}

}
