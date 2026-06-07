import java.rmi.Remote;
import java.rmi.RemoteException;
public interface ClientRemote extends Remote {
	void receiveMessage(String msg) throws RemoteException;
		
}
