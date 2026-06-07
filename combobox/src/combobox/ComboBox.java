package combobox;
import javax.swing.JComboBox;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
//import java.util.ArrayList;
public class ComboBox {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
frame.setSize(new Dimension(600,660));
frame.setLayout(null);
frame.getContentPane().setBackground(new Color(255,100,200));
String[] pays= {"france","canada","rusia"};//static array
//ArrayList<String> pays=new ArrayList();
//pays.add("algeri");
//pays.add("english");
JComboBox box=new JComboBox(pays);// venir et tranform to arrayList د/مج الصناديق
box.addItem("added success");//telque <option>en html
box.insertItemAt("inserted",0);
box.setSelectedIndex(2);
//box.removeItem("rusia");
box.removeItemAt(3);
//box.removeAllItems();
box.setBounds(10,10,50,30);
frame.add(box);

ActionListener l=e->{
	if(e.getSource()==box)
	{
		System.out.println(box.getSelectedItem());
	}
};
box.addActionListener(l);
frame.setVisible(true);

	}

}
