package date;
import java.util.*;

import javax.sound.sampled.*;
import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.time.*;
import java.time.format.DateTimeFormatter;
public class Date {
/*public Date()
{
	JFrame frame=new JFrame();
	frame.setLayout(null);
	frame.setSize(600,600);
	JLabel label=new JLabel();
	label.setBounds(50,50,300,100);
	
		DateTimeFormatter date=DateTimeFormatter.ofPattern("HH:mm:ss");
		frame.add(label);
		frame.setVisible(true);
		while(true)
		{
			LocalTime now =LocalTime.now();
			String time=now.format(date);
label.setText(time);
			

		}
		
		
	
}
*/
	public static void main(String[] args) throws InterruptedException, UnsupportedAudioFileException, IOException, LineUnavailableException {
	//new Date();
		
	
			InputStream stream=Date.class.getResourceAsStream("/alarm.wav");
		AudioInputStream audio=AudioSystem.getAudioInputStream(stream);
		Clip clip=AudioSystem.getClip();
		clip.open(audio);
			
		
		
		
		while(true)
		{
			LocalTime now=LocalTime.now();
			DateTimeFormatter date=DateTimeFormatter.ofPattern("HH:mm:ss");
			String time=now.format(date);
			System.out.println(time);
			
			if(time.equals("23:16:40"))
			{
				System.out.println("wake up pro ");
				clip.start();
			}
			Thread.sleep(1000);
			
		}
		
	}

}
