import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RpgGame {
    JFrame frame;
    JPanel panel;
    int squareWidth = 60;

    int[][] squares;
   // int playerX = 60, playerY = 60; // إحداثيات اللاعب بالبيكسل
    //int targetX = 60, targetY = 60; // وجهة
   int player_x=20;
   int player_y=20;
   int velocityX=0;
   int velocityY=0;
    Timer timer;

    public RpgGame() {
        squares = new int[][] {
            {0,0,0,0,0,0,0,0,0,0},
            {0,0,0,1,0,1,1,1,0,0},
            {0,1,1,1,2,2,2,2,2,1},
            {0,0,0,1,0,1,1,1,0,0},
            {0,0,0,1,0,1,1,1,0,0},
            {0,0,0,1,0,1,1,1,0,0},
            {0,0,0,1,0,1,1,1,0,0},
            {0,0,0,1,1,0,2,2,0,0},
            {0,2,2,1,2,1,1,1,2,2},
            {1,2,2,1,2,1,1,1,2,2}
        };

        frame = new JFrame();
        frame.setLayout(null);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel = new JPanel() {
            @Override
            public void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                for (int i = 0; i < squares.length; i++) {
                    for (int j = 0; j < squares[i].length; j++) {
                        if (squares[i][j] == 0) g2d.setPaint(Color.blue);
                        else if (squares[i][j] == 1) g2d.setPaint(Color.green);
                        else if (squares[i][j] == 2) g2d.setPaint(Color.orange);

                        g2d.fillRect(i * squareWidth, j * squareWidth, squareWidth, squareWidth);
                        g2d.setPaint(Color.black);
                        g2d.drawRect(i * squareWidth, j * squareWidth, squareWidth, squareWidth);
                    }
                }
                // رسم اللاعب (مربع أحمر)
                g2d.setPaint(Color.red);
               // g2d.fillOval(playerX + 15, playerY + 15, 30, 30); // دائري
         g2d.fillRect(player_x,player_y,30,30);
            }
        };

        panel.setBounds(0, 0, 600, 600);
        frame.add(panel);
             frame.addKeyListener(new KeyAdapter()
		{

			@Override
			public void keyPressed(KeyEvent e) {
				// TODO Auto-generated method stub
				if(e.getKeyChar()=='d')
				{
					//player_x=player_x+squareWidth;
					velocityX=15;
				}
				if(e.getKeyChar()=='q')
				{
					//player_x=player_x-squareWidth;
			velocityX=-15;
				}
				if(e.getKeyChar()=='z')
				{
				//	player_y=player_y-squareWidth;
					velocityY=-15;
				}
				if(e.getKeyChar()=='s')
				{
				//	player_y=player_y+squareWidth;
					velocityY=15;
					
				}
				panel.repaint();
			}
	
			@Override
			public void keyReleased(KeyEvent e) {
				// TODO Auto-generated method stub
			velocityX=0;
			velocityY=0;
				panel.repaint();
			}
	
		});
        // حركة تدريجية باستعمال Timer
        timer = new Timer(16, e -> {
        	 player_x += velocityX;
        	    player_y += velocityY;
            panel.repaint();
        });
        timer.start();

        // التحكم بلوحة المفاتيح
      

        frame.setVisible(true);
    }

    public static void main(String[] args) {
        new RpgGame();
    }
}
