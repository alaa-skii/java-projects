import javax.swing.JProgressBar;
import javax.swing.*;
import java.awt.*;
public class ProgressBar {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
		JProgressBar bar=new JProgressBar(0,500);
		bar.setPreferredSize(new Dimension(500,100));
		bar.setStringPainted(true);
		bar.setFont(new Font("MV Boli",Font.BOLD,25));
		bar.setForeground(Color.RED);
		bar.setBackground(Color.black);
		frame.setLayout(new FlowLayout(FlowLayout.CENTER));
		frame.setSize(new Dimension(600,600));
		frame.add(bar);
		frame.setVisible(true);
		int cmpt=500;
		//while(cmpt<=500)
		while(cmpt>=0)
		{
			bar.setValue(cmpt);
			try {
				
				Thread.sleep(50);
			}
			catch(InterruptedException e)
			{
				e.printStackTrace();
			}
			//cmpt=cmpt+1;
			cmpt=cmpt-1;
		
	}
	bar.setString("you are dead");
	}
	}
