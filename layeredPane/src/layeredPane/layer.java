package layeredPane;
import javax.swing.*;
import java.awt.*;
public class layer {
	public static void main(String[] args)
	{
		JFrame frame=new JFrame();
		frame.setSize(new Dimension(500,500));
		frame.setLayout(null);
		JLayeredPane layer=new JLayeredPane();
		JLabel label1=new JLabel();
		JLabel label2=new JLabel();
		JLabel label3=new JLabel();
		label1.setBackground(Color.BLUE);
		label1.setOpaque(true);
		label2.setBackground(Color.RED);
		label2.setOpaque(true);
		label3.setBackground(Color.YELLOW);
		label3.setOpaque(true);
		label1.setBounds(50,50,200,200);
		label2.setBounds(100,100,200,200);
		label3.setBounds(150,150,200,200);
		layer.setBounds(0,0,500,500);
        layer.add(label1);
        layer.add(label2);
        layer.add(label3);
		frame.add(layer);
		
		frame.setVisible(true);
	}
}
