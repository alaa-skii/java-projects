package boxLayout;
import javax.swing.*;
import java.awt.*;
public class BoxLayout extends JFrame{
	JLabel user;
	JLabel password;
	JTextField userText;
	JTextField passwordText;
	JButton ok;
	JButton annuler;
public BoxLayout()
{
	this.setSize(300,200);
	user=new JLabel("user: ");
	user.setBackground(Color.blue);
	user.setOpaque(true);
	password=new JLabel("password: ");
	userText=new JTextField();
	userText.setPreferredSize(new Dimension(150,20));
	userText.setMaximumSize(userText.getPreferredSize());
	passwordText=new JTextField();
	passwordText.setPreferredSize(new Dimension(150,20));
	passwordText.setMaximumSize(passwordText.getPreferredSize());
	ok=new JButton("ok");
	annuler=new JButton("annuler");
	Box hBox1=Box.createHorizontalBox();
	Box hBox2=Box.createHorizontalBox();
	Box hBox3=Box.createHorizontalBox();
	Box vBox=Box.createVerticalBox();
	//adders
	hBox1.add(user);
	 hBox1.add(Box.createHorizontalStrut(50));//«‰‘«¡ ›—«€«  »Ì‰ «·⁄‰’—Ì‰ ·ÕœÊÀ ›—«€ »Ì‰Â„« //width
	 hBox1.add(userText);
	 hBox2.add(password);
	 hBox2.add(Box.createHorizontalStrut(50));
	 hBox2.add(passwordText);
	hBox3.add(annuler);
	hBox3.add(Box.createHorizontalStrut(150));
	hBox3.add(ok);
	vBox.add(hBox1);
	vBox.add(hBox2);
	vBox.add(hBox3);
	this.add(vBox);
	
	this.setVisible(true);
}
	public static void main(String[] args) {
new BoxLayout();

	}

}
