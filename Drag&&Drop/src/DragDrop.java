import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class DragDrop {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
		frame.setSize(new Dimension(600,600));
		frame.setLayout(null);
		JLabel label=new JLabel();
label.setBackground(Color.red);
label.setOpaque(true);
label.setBounds(100,100,200,200);
		frame.add(label);
		Point pressPoint=new Point();
		label.addMouseListener(new MouseAdapter() {
			@Override
			public void mousePressed(MouseEvent e)
			{
				System.out.println("x de pressed est: "+e.getX()+", y de pressed est "+e.getY());
				pressPoint.x=e.getX();
				pressPoint.y=e.getY();
			}
		});
		label.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
				public void mouseDragged(MouseEvent e)
				{
					System.out.println("x dragged: "+e.getX()+" y dragged: "+e.getY());
				int x=label.getX()+e.getX()-pressPoint.x;
				int y=label.getY()+e.getY()-pressPoint.y;
					label.setLocation(x,y);
				}
				});
		
		
		frame.setVisible(true);

	}

}
