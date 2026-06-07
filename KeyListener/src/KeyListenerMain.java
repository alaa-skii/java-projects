import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class KeyListenerMain {

	public static void main(String[] args) {
		ImageIcon image1=new ImageIcon("5731863.png");
	Image imageRocket=image1.getImage().getScaledInstance(100,100,0); 
	ImageIcon image=new ImageIcon(imageRocket);
JFrame frame=new JFrame();
frame.setLayout(null);
JLabel label=new JLabel();
frame.getContentPane().setBackground(Color.black);
//label.setOpaque(true);
label.setBounds(50,50,100,100);
label.setIcon(image);
frame.setSize(new Dimension(600,600));
//frame.addKeyListener(new AlaaListener());//or we can use
frame.addKeyListener(new KeyListener() {
	@Override
	public void keyPressed(KeyEvent e)
	{
		   System.out.println("clicker : " + e.getKeyChar());//presses=الضغط عليه
		    System.out.println("de code: "+e.getKeyCode());
		    
		   switch(e.getKeyChar())//e.keyChar==e.key en java script
		   {
		   case 'z':label.setLocation(label.getX(),label.getY()-10);
		   break;
		   case 'd' :label.setLocation(label.getX()+10,label.getY());
		   break;
		   case 'q' :label.setLocation(label.getX()-10,label.getY());
		   break;
		   case 's':label.setLocation(label.getX(),label.getY()+10);
		   break;
		   }
		   /*or
		     switch(e.getKeyCode())
		   {
		   case 90:label.setLocation(label.getX(),label.getY()-10);
		   break;
		   case 68 :label.setLocation(label.getX()+10,label.getY());
		   break;
		   case 81 :label.setLocation(label.getX()-10,label.getY());
		   break;
		   case 83:label.setLocation(label.getX(),label.getY()+10);
		   break;
		    
		     */
	}

	@Override
	public void keyTyped(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void keyReleased(KeyEvent e) {
		// TODO Auto-generated method stub
		
	}
});



frame.add(label);
frame.setFocusable(true);
frame.setVisible(true);
	}

}
