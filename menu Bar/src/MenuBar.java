import javax.swing.*;
import java.awt.*;
import javax.swing.JMenuBar;
import javax.swing.JMenu;
import javax.swing.JMenuItem;
import java.awt.event.*;
public class MenuBar {
public static void main(String[] args)
{
	ImageIcon imageLoad=new ImageIcon("load.png");
	ImageIcon imageSave=new ImageIcon("save.png");
	ImageIcon imageExit=new ImageIcon("exit.jpeg");
	Image image1L=imageLoad.getImage().getScaledInstance(100,100,0);
	Image image2L=imageSave.getImage().getScaledInstance(100,100,0);
	Image image3L=imageExit.getImage().getScaledInstance(100,100,0);
	ImageIcon image1=new ImageIcon(image1L);
	ImageIcon image2=new ImageIcon(image2L);
	ImageIcon image3=new ImageIcon(image3L);
	JFrame frame=new JFrame();
	frame.setSize(new Dimension(600,600));
	JMenuBar bar=new JMenuBar();
	frame.setJMenuBar(bar);
	JMenu  fileMenu=new JMenu("file");
	JMenu editMenu=new JMenu("Edit");
	JMenu helpMenu=new JMenu("help");
	bar.add(fileMenu);
	bar.add(editMenu);
	bar.add(helpMenu);	
	JMenuItem load=new JMenuItem("Load");
	JMenuItem save=new JMenuItem("Save");
	JMenuItem exit=new JMenuItem("Exit");
	ActionListener listener=e->{
		if(e.getSource()==load)
		{
			System.out.println("file is loaded");
		}
		else if(e.getSource()==save)
		{
			System.out.println("file is saved");
		}
		else if(e.getSource()==exit)
		{
			//frame.dispose();
			System.exit(0);
		}
	};
	
	load.setIcon(image1);
	save.setIcon(image2);
	exit.setIcon(image3);
	
	//load.setMnemonic(KeyEvent.VK_L);//mnemonic=Alt+keyداكري (داكرة)  vertualKey L
	load.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ctrl L"), "short");
	load.getActionMap().put("short",new AbstractAction() {
		@Override
		public void actionPerformed(ActionEvent e) {
			load.doClick();//fonction تنفد كل شيء وضعته في اكشن ليستنر خاص ب العنصر المختار وكأنك ضغطت عليه يدويا
		}
	});
	save.setMnemonic(KeyEvent.VK_S);//وتعني ايضا مفتاح اختصار يفعل ب Alt+key
	exit.setMnemonic(KeyEvent.VK_E);
	fileMenu.setMnemonic(KeyEvent.VK_F);
	load.addActionListener(listener);
	save.addActionListener(listener);
	exit.addActionListener(listener);
	fileMenu.add(load);
	fileMenu.add(save);
	fileMenu.add(exit);
	
	frame.setVisible(true);

}
}
