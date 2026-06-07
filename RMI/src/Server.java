import java.net.MalformedURLException;
import java.rmi.*;
import java.rmi.server.*;
import java.rmi.registry.*;
public class Server extends UnicastRemoteObject implements  Calcul{
int prix=100;
	protected Server() throws RemoteException {
	
	}
public static void main(String[] args)
{
	System.out.println("rtx 3060 ti");
try {
	Registry registre=LocateRegistry.createRegistry(1099);
Server s=new Server();
Naming.rebind("nego", s);
} catch (Exception e) {
	
	e.printStackTrace();
} 

}
@Override
public void negociation(String nom, int nPrix) throws RemoteException {
	if(nPrix>prix)
	{
		prix=nPrix;
		System.out.println(nom+":"+prix);
	}
	
}
}
