import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.registry.*;
import java.util.Scanner;
public class Client {
	String n="";
	int p=0;
	public Client()
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("entrer votre nom");
		 n=scan.nextLine();
		while(true)
		{
			
			System.out.println("entrer le prix");
			 p=scan.nextInt();
		
		try {

			Registry registre=LocateRegistry.getRegistry(1099);
			Calcul c=(Calcul)Naming.lookup("nego");
			c.negociation(n, p);
			
		} catch (RemoteException e) {
			e.printStackTrace();
		} catch (MalformedURLException e) {
			
			e.printStackTrace();
		} catch (NotBoundException e) {
		
			e.printStackTrace();
		}
		
		}	
	}
	
public static void main(String[] args)
{
	new Client();
}
}
