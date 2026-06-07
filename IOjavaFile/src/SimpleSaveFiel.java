import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class SimpleSaveFiel {
	public SimpleSaveFiel()
	{
	try {
		File file=new File("C:\\Users\\Alaad\\Desktop\\hello.txt");
		boolean fileCreated=file.createNewFile();//إذا وضعت نتيجة الدالة في متغير، الدالة تُنفَّذ مرة واحدة فقط، لكن بدل ما تعيد كتابتها في كل شرط، تحفظ النتيجة وتستخدمها
		if(fileCreated==true)//method return true if file not exist false if exist
		{
	System.out.println(file.getName());
	FileWriter writer=new FileWriter(file);
	writer.write("hello bro how are you");
	 writer.write("\n");
	 writer.write("new line success");
	writer.close();
	System.out.println("writing been succes ");
	
		}
		
	else if(fileCreated==false) {
		System.out.println("file already existing");
		//FileReader reader=new FileReader(file);//يقرأ حلرف بحرف بطيء
		BufferedReader reader=new BufferedReader(new FileReader(file));//يقرأ سطر بسطر سريع بضل استخدامه للداكرة الموءقتة
		String line;
		while((line=reader.readLine())!=null)
		{
			System.out.println(line);
		}
		reader.close();
	}
	}
catch(IOException e)
	{
	System.out.println("file error create");
	}
}
}
