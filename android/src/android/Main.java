package android;
import javax.swing.*;
import javax.swing.border.Border;
//import javax.swing.border.LineBorder; si utulise newBorder
import java.awt.*;
//import javax.swing.JPanel;
//import java.awt.Color
//import javax.swing.JFrame
//import javax.swing.JLabel//ملصق او جزء مثل div
//import javax.swing.ImageIcon
//import java.awt.Font;
//import javax.swing.Border.border;
//import javax.swing.JButton;
public class Main {
public static void main(String[] args)
{
	ImageIcon icon=new ImageIcon("facebook.png");
	
 JButton button=new JButton();
 button.setBackground(Color.green);
 button.setBounds(0,0,400,100);
 button.setIcon(icon);
 button.setText("click me");

 button.addActionListener(e->{
	 System.out.println("thanks");
	 button.setEnabled(false);
	 });
	JPanel redPanel=new JPanel();
	redPanel.setBackground(Color.RED);
	redPanel.setBounds(0,0,400,400);
	JPanel bluepanel=new JPanel();
	bluepanel.setBackground(Color.BLUE);
	bluepanel.setBounds(400,0,400,400);
	JLabel label=new JLabel();
	label.setText("hello user");
	ImageIcon image2=new ImageIcon("7.jpg");

	label.setIcon(image2);//icon est une petit image
	label.setBounds(0, 0, 500, 500);//المقاييس
JFrame frame=new JFrame();
	
	frame.setSize(900,600);//x et y dimensions
	frame.setTitle("app");
	frame.setResizable(true);//امكانية تغيير الحجم
	frame.setLayout(null);//لتحكم الكامل في label plan manager (مرتبة تلقائيا)
	ImageIcon image=new ImageIcon("ragnar.png");//nb3to llconstructeur wsh ry7in n3aljo
frame.setIconImage(image.getImage());
frame.getContentPane().setBackground(new Color(10,20,100));//  ااخد محتولى جزء من اللوحة داك الدي يمكننا الكابة ووضع الصور والخلفيات فيه
//frame.getContentPane().setBackground(Color.green);//اعطي اللون الاخضر الموجود مسبقا في الكلاص كولور لان اخضر هو سمة متغير ثابت في الكلاص نستطيع استدعائه مباشرة دون الحاجة لانشاء كائن static variable
label.setHorizontalTextPosition(JLabel.CENTER);//عيين موضع النص افقيا بالنسبة  للصورة
label.setVerticalTextPosition(SwingConstants.BOTTOM);//label تعيين موضع النص عموديًا (أعلى/وسط/أسفل) بالنسبة للصورة داخل 
label.setForeground(Color.green);//font-color
label.setFont(new Font("MV Boli",Font.BOLD,24));//font-family+font-style+font-size
label.setIconTextGap(10);//la distance entre le text et licon(image)
label.setBackground(Color.YELLOW);
label.setOpaque(true);
Border b=BorderFactory.createLineBorder(Color.green,3);//nous peut ecrire =new LineBorder() mais la meieur est la method static BorderFactory.createLineBorder//b est import est objet declarer deja
label.setBorder(b);
label.setHorizontalAlignment(JLabel.CENTER);
label.setVerticalAlignment(JLabel.CENTER);
frame.add(redPanel);
frame.add(bluepanel);
bluepanel.setLayout(null);//pour setbounds de label est travaille
bluepanel.add(label);//label dans une panel panel telque div
//frame.add(label);
redPanel.setLayout(null);
redPanel.add(button);//اللوحة الحمراء
frame.setVisible(true);//تتحط هنا باش يظهر مع البدية وش كاين في النافدة مش حتى تكبر وتصغر في النفدة بش يبان وش ف نصها
}
}
