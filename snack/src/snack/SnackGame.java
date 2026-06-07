package snack;
import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Random;


public class SnackGame extends KeyAdapter implements ActionListener{
	Clip clip;
	Color[]colors= {Color.cyan,Color.BLACK,Color.PINK,Color.RED,Color.LIGHT_GRAY,};
	ArrayList<Point>snake=new ArrayList<>();
	JFrame frame;
	JPanel panel;
	JLabel label;
	int score=0;
	int i;
	int snake_width=10;
	int snake_height=10;
	int snake_x=10;
	int snake_y=10;
	int speed=4;
	int apple_x;
	int apple_y;
	int appleHeight=10;
	int appleWidth=10;
	
	char key;//''//and string ""
	Timer timer;
	Random random;
	Random randomColor;
public SnackGame() throws UnsupportedAudioFileException, IOException, LineUnavailableException
{
	InputStream stream=getClass().getResourceAsStream("/ffmpeg.wav");
	AudioInputStream audio=AudioSystem.getAudioInputStream(stream);
	 clip=AudioSystem.getClip();
	clip.open(audio);
	random=new Random();
	 apple_x=random.nextInt(560-appleHeight);
	 apple_y=random.nextInt(560-appleWidth);
	System.out.println(apple_x);
	frame=new JFrame();
	frame.setBounds(500,200,800,600);
	frame.setFocusable(true);
	frame.setLayout(null);
	frame.setTitle("SNAKE GAME");
//	frame.setUndecorated(true); // يخفي العنوان والإطار
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setResizable(false);
	snake.add(new Point(snake_x,snake_y));
	panel=new JPanel() {
		@Override
		public void paintComponent(Graphics g)
		{
			super.paintComponent(g);
			Graphics2D g2d=(Graphics2D)g;
			//g2d.rotate(Math.toRadians(deg),snack_x+(snack_width/2),snack_y+(snack_height/2));//التدوير حول مركز المستطيل وليس المستطيل
			g2d.setPaint(Color.green);
			
			for (int i = snake.size() - 1; i >= 0; i--) {
			//	Point p = snake.get(i);
				g2d.fillRect(/*p.x*/snake.get(i).x, snake.get(i).y, snake_width, snake_height);
				
				}
			//cretae apple
			g2d.setPaint(Color.orange);
			g2d.fillRect(apple_x,apple_y,appleHeight,appleWidth);
			
			
		}
		
	};
	panel.setBounds(0,0,560,560);
	panel.setBackground(Color.black);
	frame.addKeyListener(this);
	frame.setFocusable(true);
	frame.requestFocus();
label=new JLabel();
label.setBounds(565,0,230,400);
label.setBackground(Color.blue);
label.setOpaque(true);
label.setForeground(Color.white);
label.setFont(new Font("Georgia",Font.BOLD,29));
	frame.add(label);
	timer=new Timer(10,this);//this=>actionPerformed
	timer.start();
	clip.start();
	
	frame.add(panel);
	frame.setVisible(true);
}
	
	public static void main(String[] args) throws UnsupportedAudioFileException, IOException, LineUnavailableException {
		new SnackGame();

	}

	@Override
	public void keyPressed(KeyEvent e) {
		key=e.getKeyChar();
	}
	@Override
	public void actionPerformed(ActionEvent e) {
		
		label.setText("Score:"+score);
		if(key=='d')
		{
			snake_x=snake_x+speed;
		snake.add(new Point(snake_x,snake_y));
//remove() delete item and index 
		//when 0 is deleting and head in 1 deplace 1->0   or when we have body in 1 and 2 head in 3 and 0 checked delet head->2 body ->1 body->0
				if(eating()==false)
				{
					snake.remove(0);
				}
				
			panel.repaint();
		}
		if(key=='q')
		{
			snake_x=snake_x-speed;
			snake.add(new Point(snake_x,snake_y));


			if(eating()==false)
			{
				snake.remove(0);
			}
			panel.repaint();
		}
		if(key=='z')
		{
			snake_y=snake_y-speed;
			snake.add(new Point(snake_x,snake_y));


			if(eating()==false)
			{
				snake.remove(0);
			}
			
			panel.repaint();
		}
		if(key=='s')
		{
			snake_y=snake_y+speed;
			snake.add(new Point(snake_x,snake_y));


			if(eating()==false)
			{
				snake.remove(0);
			}
			panel.repaint();
		}
		if((snake_x+snake_width)>=panel.getWidth() || snake_x<0 || snake_y<0 || (snake_y+snake_height)>=panel.getHeight())
		{
			timer.stop();
			clip.stop();
			JOptionPane.showMessageDialog(frame,"you are lose","warning",JOptionPane.WARNING_MESSAGE);
			restart();
		}
	}
	public boolean eating()
	{
		int snakeLeft=snake_x;
		int snakeTop=snake_y;
		int snakeButtom=snake_y+snake_height;
		int snakeRight=snake_x+snake_width;
		if(snakeRight>=apple_x && snakeLeft<=apple_x+appleWidth && snakeButtom>=apple_y && snakeTop<=apple_y+appleHeight)
		{
			random=new Random();
			 apple_x=random.nextInt(560-appleHeight);
			 apple_y=random.nextInt(560-appleWidth);
			 score=score+1;
			randomColor=new Random();
			int c=randomColor.nextInt(colors.length);
			 panel.setBackground(colors[c]);
			 
			 panel.repaint();
		
		
			 return true;
		}	
		return false;
	}
	public void restart()
	{
		snake_x=250;
		snake_y=250;
		score=0;
		snake.clear();
		snake.add(new Point(snake_x,snake_y));
		clip.setFramePosition(0);
		clip.start();
		timer.start();
	}
	
}
