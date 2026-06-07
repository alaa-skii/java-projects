import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;

public class SnackFollow implements MouseMotionListener{
	Timer timer;
	int speed=5;
	int target_x;
	int target_y;
	JPanel panel;
	int snack_x=10;
	int snack_y=10;
	Point point;
public SnackFollow()
{
	JWindow window =new JWindow();
	window.setSize(1600, 1600);
	
	window.addMouseMotionListener(this);
	window.setLayout(null);
	window.setBackground(new Color(0,0,0,1));
	panel=new JPanel() {
		@Override
		public void paintComponent(Graphics g)
		{
			Graphics2D g2d=(Graphics2D) g;
			g2d.setPaint(Color.black);
			g2d.fillRect(snack_x, snack_y, 10, 10);
		}
	};
	timer=new Timer(30,e-> {
		if(target_x>snack_x)snack_x=snack_x+speed;
		if(target_x<snack_x)snack_x=snack_x-speed;
			if(target_y>snack_y)snack_y=snack_y+speed;
				if(target_y<snack_y)snack_y=snack_y-speed;
				panel.repaint();
	});
	timer.start();
	panel.setBounds(0,0,1580, 1580);
	window.add(panel);
	window.setVisible(true);
}
	public static void main(String[] args) {
		new SnackFollow();
	}
	@Override
	public void mouseDragged(MouseEvent e) {
		
		
	}
	@Override
	public void mouseMoved(MouseEvent e) {
		
		System.out.println(e.getX()+","+e.getY());
		target_x=e.getX();
		target_y=e.getY();
		
	}

}
