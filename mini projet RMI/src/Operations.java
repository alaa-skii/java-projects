import java.rmi.*;
public interface Operations extends Remote {
	public String getMessage()throws RemoteException;
	public void setMessageToServer(String m)throws RemoteException;
	public void registreClients(ClientRemote c)throws RemoteException;
	public void setMessageToClients(String me)throws RemoteException;
}
