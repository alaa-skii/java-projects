
public class Synchor extends Thread {
	String text;
public Synchor(String t)
{
	text=t;
}
@Override
public void run()
{
	for(int i=0;i<500;i++)
	{
		System.out.println(text);
	}
}

}
