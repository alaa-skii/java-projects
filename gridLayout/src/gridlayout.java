import javax.swing.*;
import java.awt.GridLayout;
import java.awt.*;
public class gridlayout {
public static void main(String[] args)
{
JFrame frame=new JFrame();
frame.setSize(500,500);
frame.setLayout(new GridLayout(2,5,5,5));//rows,cols,left,top مخطط الشبكة
JButton button1=new JButton("1");
frame.add(button1);
frame.add(new JButton("2"));
frame.add(new JButton("3"));
frame.add(new JButton("4"));
frame.add(new JButton("5"));
frame.add(new JButton("6"));
frame.add(new JButton("7"));
frame.add(new JButton("8"));
frame.add(new JButton("9"));
frame.setVisible(true);
}
}
