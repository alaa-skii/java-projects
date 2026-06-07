import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
public class SaveWithFileChooser {
	FileWriter writer;
	BufferedReader reader;
	JFrame frame;
	File file;
	File file2;
	JButton button;
	JButton button2;
	JFileChooser fileChooser;
	JFileChooser fileChooser2;
	public SaveWithFileChooser() {
	 frame=new JFrame();
	frame.setSize(new Dimension(750,600));
	frame.setLayout(null);
fileChooser=new JFileChooser();
fileChooser2=new JFileChooser();
JTextArea text=new JTextArea(20,20);
text.setBackground(Color.green);
text.setFont(new Font("Arial",Font.BOLD,15));
text.setBounds(100,100,400,400);
frame.add(text);
button=new JButton("write in the file");
button2=new JButton("Read file");
button.setBounds(520,300,200,50);
button2.setBounds(520,200,200,50);
frame.add(button);
frame.add(button2);
button.addActionListener(new ActionListener() {
	@Override
	public void actionPerformed(ActionEvent e)
	{
		int r=fileChooser.showSaveDialog(frame);
		System.out.println(r);//or null//exucute and show result
	if(r==0)
	{
		try {
			file=fileChooser.getSelectedFile();
			writer=new FileWriter(file);
		 writer.write(text.getText());
		 writer.close();
		}
		catch(IOException f)
		{
			System.out.println("you have problem");
		}
	}
	}
});
button2.addActionListener(new ActionListener(){
		@Override
		public void actionPerformed(ActionEvent e)
		{
			
int re=fileChooser2.showOpenDialog(frame);	
if(re==0)
{
try {
		file2=fileChooser2.getSelectedFile();
		String allText=file2.getName()+":\n";
		text.setText(allText);
		reader=new BufferedReader(new FileReader(file2));
		String line;
		while((line=reader.readLine())!=null)
				{
			allText=allText+line+"\n";
			text.setText(allText);
				}
	}
	catch(IOException fa) {
		System.out.println("error");
	}
}
		}
});
frame.setVisible(true);
}
}