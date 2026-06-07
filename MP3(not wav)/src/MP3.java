import javax.swing.*;
import java.awt.*;
import javazoom.jl.player.Player;
import java.util.*;
import java.io.*;
public class MP3 {

	public static void main(String[] args) {
		JFrame frame=new JFrame();
		JButton start=new JButton("start");
		frame.setLayout(null);
		frame.setSize(600,600);
		frame.add(start);
		start.setBounds(10, 10, 150, 20);
		
		start.addActionListener(e->{
			try {
				FileInputStream file=new FileInputStream("file.mp3");
				Player player=new Player(file);
				player.play();
			}
			catch(Exception ex)
			{
		System.out.println("error");
			}
			
		});
		frame.setVisible(true);
}
}
