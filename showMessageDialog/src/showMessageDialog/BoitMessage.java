package showMessageDialog;
import javax.swing.JOptionPane;
import javax.swing.ImageIcon;
public class BoitMessage {

	public static void main(String[] args) {
		ImageIcon icon=new ImageIcon("facebook.png");
		String[] reponses= {"yeaaaah","oooh noooo"};
		//JOptionPane.showMessageDialog(null,"message","titl",JOptionPane.ERROR_MESSAGE);
		//JOptionPane.showMessageDialog(null,"message","titl",JOptionPane.PLAIN_MESSAGE);
		//JOptionPane.showMessageDialog(null,"message","titl",JOptionPane.INFORMATION_MESSAGE,icon);//من الافضل عدم وضع icon
		//JOptionPane.showMessageDialog(null,"message","titl",JOptionPane.WARNING_MESSAGE,icon);//nous peux creer une objet mes la method static la meilleur utulise la classe directement
		
	//int a=	JOptionPane.showConfirmDialog(null,"message","titl",JOptionPane.YES_NO_OPTION);
	//System.out.println(a);
		//String message= JOptionPane.showInputDialog("entrer votre nom stp");
		
		//JOptionPane.showMessageDialog(null, message,"hello "+message,JOptionPane.WARNING_MESSAGE,icon);
	JOptionPane.showOptionDialog(null, "message","titl",JOptionPane.YES_NO_CANCEL_OPTION,JOptionPane.ERROR_MESSAGE,icon,reponses,null);	
	}

}
