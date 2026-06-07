import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MouseListen {

	public static void main(String[] args) {
		ImageIcon icon1n=new ImageIcon("sourire.png");
		ImageIcon icon2n=new ImageIcon("emoji.png");
		ImageIcon icon3n=new ImageIcon("triste.png");
		ImageIcon icon4n=new ImageIcon("pleurs.png");
		ImageIcon icon5n=new ImageIcon("deception.png");
		Image icon1L=icon1n.getImage().getScaledInstance(300,300,0);
		Image icon2L=icon2n.getImage().getScaledInstance(300,300,0);
		Image icon3L=icon3n.getImage().getScaledInstance(300,300,0);
		Image icon4L=icon4n.getImage().getScaledInstance(300,300,0);
		Image icon5L=icon5n.getImage().getScaledInstance(300,300,0);
		
		ImageIcon icon1=new ImageIcon(icon1L);
		ImageIcon icon2=new ImageIcon(icon2L);
		ImageIcon icon3=new ImageIcon(icon3L);
		ImageIcon icon4=new ImageIcon(icon4L);
		ImageIcon icon5=new ImageIcon(icon5L);
		
		JFrame frame=new JFrame();
		frame.setSize(new Dimension(600,600));
		frame.setLayout(null);
		JLabel label=new JLabel();
		label.setBounds(100,100,300,300);
		label.setPreferredSize(new Dimension(100,100));
		//label.setBackground(Color.black);
	label.setIcon(icon1);
		//label.setLocation(0,0);
		label.setOpaque(true);
		
label.addMouseListener(new MouseListener() {
	
	@Override
	public void mouseEntered(MouseEvent e)
	{
		//label.setBackground(Color.blue);
		label.setIcon(icon2);
	}
	@Override
	public void mouseClicked(MouseEvent e)
	{
		//label.setBackground(Color.GREEN);
	}
	@Override
	public void mousePressed(MouseEvent e)
	{
		//label.setBackground(Color.RED);
		label.setIcon(icon3);
	}
	@Override
	
	public void mouseReleased(MouseEvent e)
	{
		//label.setBackground(Color.YELLOW);
		label.setIcon(icon5);
	}
	@Override
	public void mouseExited(MouseEvent e) {
		//label.setBackground(Color.PINK);
		label.setIcon(icon4);
		
	}
	
	
});
		
		
		System.out.println(icon1n.getIconWidth()+" scalled to "+icon1.getIconWidth());
		frame.add(label);
		frame.setVisible(true);
	}

}
