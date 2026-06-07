import javax.swing.*;
import java.awt.*;
import javax.swing.JTextArea;
public class TextAreaJava {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
		frame.setSize(new Dimension(600,600));
		frame.setLayout(new FlowLayout(FlowLayout.LEFT,20,100));
JTextArea text=new JTextArea(10,30);
text.setBackground(Color.GRAY);
//text.setPreferredSize(new Dimension(100,100));
frame.add(text);
frame.setVisible(true);

	}

}
