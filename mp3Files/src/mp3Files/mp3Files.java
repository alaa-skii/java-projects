package mp3Files;
import javax.sound.sampled.*;
import java.util.*;
import java.io.*;
public class mp3Files {

	public static void main(String[] args) {
		new Mp3Graphic();
		/*	Scanner scaner=new Scanner(System.in);
		try {
			File file=new File("ffmpeg.wav");
			AudioInputStream audio=AudioSystem.getAudioInputStream(file);
			Clip clip=AudioSystem.getClip();
			clip.open(audio);
			String choix="";
			while(!choix.equals("q"))
			{
				System.out.println("succes");
				choix=scaner.nextLine();
			
			switch(choix)
			{
			case "s":clip.start();
			Thread.sleep(5000);
			clip.stop();
			break;
			case "p":clip.stop();
			break;
			case "0":clip.setFramePosition(0);
			break;
			case "q":clip.close();
			break;
			}

		}
			
		}
		catch(Exception e)
		{
			System.out.println("error");
		}*/
		
	}

}
