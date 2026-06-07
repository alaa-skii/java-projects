
public class MainThread {
public MainThread()
{
	
	/*afficher_j();
	afficher_s();
	afficher_n();*/
}
	public static void main(String[] args) {
		//new MainThread();
		Synchor t1=new Synchor("bonjour");
		Synchor t2=new Synchor("bonsoir");
		Synchor t3=new Synchor("\n");
		t1.start();
		t2.start();
		t3.start();
	}
	/*public void afficher_j()
	{
		for(int i=0;i<500;i++)
		{
			System.out.println("bonjour");
		}
	}
	public void afficher_s()
	{
		for(int i=0;i<500;i++)
		{
			System.out.println("bonsoir");
		}
	}
	public void afficher_n()
	{
		for(int i=0;i<500;i++)
		{
			System.out.println("\n");
		}
	}*/
}
