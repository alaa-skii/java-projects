
	import java.awt.*;
	import javax.swing.*;
	import javax.swing.Timer;
	import java.awt.event.*;
	public class Game { 
	    int x=0;
		int y=0;
		int xVelocity=2;
		int yVelocity=3;
		ImageIcon image;
		Image image1;
		Image image2;
		ImageIcon imageSpace;
		Image imageSpace1;
		Image imageSpace2;
		int border_width=1500;
		int border_height=900;
		public Game(){
			 
				 image=new ImageIcon("virusAlien.png");
				 image1=image.getImage().getScaledInstance(200, 200, 0);
				 image2=new ImageIcon(image1).getImage();
				 imageSpace=new ImageIcon("space.jpg");
				 imageSpace1=imageSpace.getImage().getScaledInstance(1500, 900, 0);
				 imageSpace2=new ImageIcon(imageSpace1).getImage();
			JFrame frame=new JFrame();
			frame.setLayout(null);
			frame.setSize(1516,939);
			JPanel panel=new JPanel() {
				@Override
				public void paintComponent(Graphics g)
				{
					//super.paintComponent(g);
					Graphics2D g2D=(Graphics2D) g;
					//
					//g2D.setPaint(Color.RED); // اختر أي لون تريد
					//g2D.fillRect(x, y, 200, 200); // نفس أبعاد الصورة
					//
					g2D.drawImage(imageSpace2,0,0,null);
					g2D.drawImage(image2,x,y,null);
				}
			};
			panel.setBounds(0,0,border_width,border_height);
			panel.setBackground(Color.black);
			panel.setOpaque(true);
			frame.add(panel);
			Timer timer=new Timer(10,new ActionListener() {//or this and create in actionPerfomrmed nuyyom the class
				public void actionPerformed(ActionEvent e)
				{
					if(border_width-image2.getWidth(null)<=x || x<0)
					{
						xVelocity=xVelocity*(-1);
					}
					
					x=x+xVelocity;
					
					
					if(y<0 || border_height<=y+image2.getHeight(null))
					{
					
						yVelocity=yVelocity*(-1);
					}
					y=y+yVelocity;
					panel.repaint();
				
				}
			});
			timer.start();
			frame.setVisible(true);

			}
		}
		

