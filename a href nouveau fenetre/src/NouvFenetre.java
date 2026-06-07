import javax.swing.*;
import java.awt.*;
import javax.swing.JOptionPane;
public class NouvFenetre {
	public static void main(String[] args) {

JFrame frame=new JFrame();
frame.setSize(500,500);
frame.setLayout(null);

JButton button=new JButton("hello");
button.setBounds(50, 50, 150, 50);
frame.add(button);
frame.setVisible(true);
button.addActionListener(e->{
	frame.dispose();
	new Frame2Added();
	
});

	}

}
