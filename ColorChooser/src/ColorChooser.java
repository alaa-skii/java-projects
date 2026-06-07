import javax.swing.*;
import java.awt.*;
import java.io.*;
public class ColorChooser {

	public static void main(String[] args) {
JFrame frame=new JFrame();
JLabel label=new JLabel();
JButton button=new JButton("choisir color");
frame.setSize(600,600);
frame.setLayout(new FlowLayout());
label.setBackground(Color.black);
label.setOpaque(true);
label.setPreferredSize(new Dimension(300,300));
frame.add(label);
frame.add(button);
button.addActionListener(e->{
	JColorChooser colorChooser=new JColorChooser();
	Color color=colorChooser.showDialog(null, "hello bro", Color.RED);//null,titleFrame,FirstColorDone
	label.setBackground(color);
});

frame.setVisible(true);

	}

}
