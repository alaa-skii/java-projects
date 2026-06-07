import javax.swing.*;
import java.awt.*;
import java.io.File;
public class FileChooser {

	public static void main(String[] args) {
JFrame frame=new JFrame();
frame.setLayout(new FlowLayout());
frame.setSize(new Dimension(600,600));
frame.getContentPane().setBackground(Color.black);
JButton button=new JButton();
button.setText("select file");
button.setPreferredSize(new Dimension(300,41));
frame.add(button);
button.addActionListener(e->{
	JFileChooser fileChooser=new JFileChooser();
	fileChooser.setCurrentDirectory(new File("."));//currentDirectory=المجلد الحالي
	//int reponse=fileChooser.showOpenDialog(null);
	int reponse=fileChooser.showSaveDialog(null);
	System.out.println(reponse);
	if(reponse==0)
	{
		File file=new File(fileChooser.getSelectedFile().getAbsolutePath());//absolutePath=المسار الكامل  
		System.out.println(file);
	}
});

		frame.setVisible(true);
	}

}
