package break_game;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.net.URISyntaxException;

public class BreakGame implements KeyListener,ActionListener{
	JLabel label;
	JPanel menu;
	int score=0;
	int i;
	int j;
	int rows=4;
	int cols=4;
	//int[][] breaks=new int[rows][cols];
	boolean[][] breaks=new boolean[rows][cols];
	int brick_x;
	int brick_y;
	int width_break=130;
	int height_break=15;
	JPanel panel;
	Timer timer;
int player_x=300;
int player_speed=10;
int ball_x=90;
int ball_y=240;
int x_dir=2;
int y_dir=-2;
int cmpt=0;
JButton restart;
public BreakGame() throws URISyntaxException, UnsupportedAudioFileException, IOException, LineUnavailableException {
	
	JFrame frame=new JFrame();

	frame.setBounds(500,100,600,600);
	frame.setTitle("break game");
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setResizable(false);
	for(int i=0;i<rows;i++)
	{
		for(int j=0;j<cols;j++)
		{
			//breaks[i][j]=1;//visible
			breaks[i][j]=true;//visible
		}
	}
	//File file=new File(getClass().getResourceAsStream("/audio.wav").toURI());
	InputStream audioSrc = getClass().getResourceAsStream("/audio.wav");
	AudioInputStream audio = AudioSystem.getAudioInputStream(new BufferedInputStream(audioSrc));

	//AudioInputStream audio=AudioSystem.getAudioInputStream(audioSrc);
	Clip clip=AudioSystem.getClip();
	menu=new JPanel();
	menu.setBackground(Color.black);
	menu.setBounds(0,0,600,600);
	menu.setLayout(null);
	clip.open(audio);
	clip.start();
	JButton start=new JButton("start");
	
	 panel=new JPanel() {
		@Override
		public void paintComponent(Graphics g)
		{
	        //super.paintComponent(g); // مهم جداً

			Graphics2D g2d=(Graphics2D) g;
			g2d.setColor(Color.black);
			g2d.fillRect(0,0,600,600);
			g2d.setColor(Color.GREEN);
			g2d.fillRect(player_x,500,140,10);
			g2d.setPaint(Color.yellow);
			g2d.fillOval(ball_x,ball_y,15,15);
			
			for(i=0;i<rows;i++)
			{
				for(j=0;j<cols;j++)
				{
					if(breaks[i][j]==true)//true
					{
					int brick_x=j*(width_break+10)+10;
					int brick_y=i*(height_break+10)+10;
					g2d.setPaint(Color.white);
					g2d.fillRect(brick_x, brick_y, width_break, height_break);
					
					
				}
			}
			
		}
	 }
	};

	 timer = new Timer(10,this);
	 //timer.start();
	 frame.setLayout(null);
	 panel.setLayout(null);
	 panel.setBounds(0,0,584,565);
	 restart=new JButton("restart");
	 restart.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
		restart();
			panel.requestFocusInWindow();//setFocusable(true) = يسمح للـ panel أن يكون عندو focus لكن ما يعطيه
//requestFocusInWindow() = يطلب أن يأخذ الـ focus فعليًا
			
		}
		 
	 });
	 label=new JLabel();
	 label.setBackground(Color.yellow);
	 label.setOpaque(true);
	 label.setBounds(0,450, 150, 40);
	
	 panel.add(label);
		restart.setBounds(0,520,150,40);
		panel.add(restart);
		panel.setVisible(false);
		start.setBounds(150,200,300,40);
		start.setBackground(Color.green);
		start.addActionListener(e->{
			clip.close();
			menu.setVisible(false);
			panel.setVisible(true);
			try {
				Thread.sleep(1000);
				timer.start();
				panel.requestFocusInWindow();
			} catch (InterruptedException e1) {
				e1.printStackTrace();
			}
			
		});
		menu.add(start);
		frame.add(menu);
	frame.add(panel);
	panel.setFocusable( true);
	panel.addKeyListener(this);
	
	frame.setVisible(true);
}




	public static void main(String[] args) throws URISyntaxException, UnsupportedAudioFileException, IOException, LineUnavailableException {
	new BreakGame();
	}
	
	
@Override
public void keyPressed(KeyEvent e)
{
	System.out.println("clicked");
	if(e.getKeyChar()=='d')
	{
		player_x=player_x+player_speed;
	}
	if(e.getKeyChar()=='q')
	{
		player_x=player_x-player_speed;
	}
}
	@Override
	public void keyReleased(KeyEvent e)
	{
		
	}
	@Override
	public void keyTyped(KeyEvent e)
	{
		
	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(player_x<=0)
		{
			player_x=0;
		}
		else if((player_x+140)>=panel.getWidth())
		{
			player_x=panel.getWidth()-140;
		}
		
		ball_x=ball_x+x_dir;
		ball_y=ball_y+y_dir;
		
		int ball_top=ball_y;
		int ball_left=ball_x;
		int ball_buttom=ball_y+15;
		int ball_right=ball_x+15;
		int player_top=500;
		int player_left=player_x;
		int player_right=player_x+140;
		int player_buttom=500+10;
		
		
		
		if(ball_x<=0) {
			x_dir=-(x_dir);
		}
		if(ball_y<=0) {
			y_dir=-(y_dir);
		}
		if(ball_x>=panel.getWidth()-15) {//15 la taille du ballon
			x_dir=-(x_dir);	
		}
		if(ball_y>=panel.getHeight()-15) {
			timer.stop();
			JOptionPane.showMessageDialog(panel,"game over you lose","game over",JOptionPane.WARNING_MESSAGE);
			restart();
		}
		
		if(ball_right>=player_left && ball_left<=player_right && ball_buttom>=player_top)
		{
			y_dir=-(y_dir);
		  //  ball_y = player_top - 15; // نثبت الكرة فوق المضرب مباشرة

		}
		for(i=0;i<rows;i++)
		{
			for(j=0;j<cols;j++)
			{
				if(breaks[i][j] == true) // إذا الطوبة مازالت موجودة
		        {
		            int brick_x = j * (width_break + 10);
		            int brick_y = i * (height_break + 10);

		            if(ball_right>=brick_x && ball_left<=brick_x+width_break && brick_y+height_break>=ball_top && ball_buttom>=brick_y)
		            {
		            	score=score+10;
		            	 label.setText(String.valueOf(score));
		                y_dir = -y_dir;
		                breaks[i][j] = false; // نكسر الطوبة
		           cmpt=cmpt+1;
		           if(cmpt==(rows*cols))
		           {
		        	   timer.stop();
		        	   JOptionPane.showMessageDialog(panel,"you win","game over",JOptionPane.WARNING_MESSAGE);
		        	  panel.setVisible(false);
		        	  menu.setVisible(true);
		        	  restart();
		           }
		            }
		        }
		
		
			}
			}
		panel.repaint();
	}
	public void restart()
	{
		score=0;
	player_x=300;
		player_speed=10;
ball_x=90;
	ball_y=240;
	x_dir=2;
	y_dir=-2;
	cmpt=0;
		for(i=0;i<rows;i++)
		{
			for(j=0;j<cols;j++)
			{
				breaks[i][j]=true;
			}
		}
		timer.start();
	}
}
