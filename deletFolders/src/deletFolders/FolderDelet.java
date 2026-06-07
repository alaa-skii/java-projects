package deletFolders;
import java.io.File;

public class FolderDelet {//deleting file
	/*public FolderDelet(){
		File file=new File("D:\\txt.txt");
		file.delete();
	}*/
	public FolderDelet(){
		File folder=new File("D:\\c_fasih");
		if(folder!=null)
		{
			File[] files=folder.listFiles();//قائمة الملفات التي داخل الدايراكتوري المجلد
			for(int i=0;i<files.length;i++)
			{
				files[i].delete();
			}
			if(folder.delete())
				{
				System.out.println("success");
				}
		}
	}
    public static void main(String[] args) {

    	new FolderDelet();
    	
    }
}
