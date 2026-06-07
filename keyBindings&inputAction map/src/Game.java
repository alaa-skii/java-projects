import java.awt.*;
import java.awt.event.*;
import javax.swing.*;


public class Game  {
	JLabel label;
	JFrame frame;
	Action upAction;
	Action downAction;
	Action leftAction;
	Action rightAction;
	Game()
	{
		 frame=new JFrame();
		frame.setSize(new Dimension(600,600));
		frame.setLayout(null);
 label=new JLabel();
	label.setBounds(50,50,100,100);
	label.setBackground(Color.green);
	label.setOpaque(true);
	frame.add(label);
	upAction=new UpAction();
	downAction=new DownAction();
	leftAction=new LeftAction();
	rightAction=new RightAction();
	
	label.getInputMap().put((KeyStroke.getKeyStroke('z')),"top");//يجب استخدام متغيرات من نوع action
	label.getActionMap().put("top",upAction);
	
	label.getInputMap().put((KeyStroke.getKeyStroke('s')),"but");
	label.getActionMap().put("but",downAction);
	
	label.getInputMap().put((KeyStroke.getKeyStroke('q')),"left");
	label.getActionMap().put("left",leftAction);
	
	label.getInputMap().put((KeyStroke.getKeyStroke('d')),"right");
	label.getActionMap().put("right",rightAction);
	
	
	frame.setVisible(true);
	
	
	}
	public class UpAction extends AbstractAction{
	@Override
	public void actionPerformed(ActionEvent e) {
		label.setLocation(label.getX(),label.getY()-10);
	}
	}
	public class DownAction extends AbstractAction{
		@Override
		public void actionPerformed(ActionEvent e) {
			label.setLocation(label.getX(),label.getY()+10);
		}
		}
	public class LeftAction extends AbstractAction{
		@Override
		public void actionPerformed(ActionEvent e) {
			label.setLocation(label.getX()-10,label.getY());
		}
		}
	public class RightAction extends AbstractAction{
		@Override
		public void actionPerformed(ActionEvent e) {
			label.setLocation(label.getX()+10,label.getY());
		}
		}
	
}
