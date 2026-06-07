import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MouseMotionListene {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
		frame.setSize(new Dimension(600,600));
		frame.setLayout(null);
		frame.setLocation(350,200);
		JLabel label=new JLabel();
		label.setBackground(Color.red);
		label.setOpaque(true);
		label.setBounds(50,50,100,100);
		
		label.addMouseMotionListener(new MouseMotionAdapter() {
			@Override
			public void mouseDragged(MouseEvent e)
			{
				System.out.println("x: "+e.getX()+" y: "+e.getY());
			}
	
			/*
			 @Override 
			 public void mouseMoved(MouseEvent e)
			{
				System.out.println("x: "+e.getX()+" y: "+e.getY());
			}*/
		});
		
		
		frame.add(label);
		frame.setVisible(true);

	}

}
