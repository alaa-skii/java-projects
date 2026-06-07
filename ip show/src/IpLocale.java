import java.net.*;

public class IpLocale {
public static void main(String args[])
{
	try {
		InetAddress address=InetAddress.getLocalHost();
		System.out.println("name:"+address.getHostName());
		System.out.println("ip(address):"+address.getHostAddress());
	}
	catch(Exception e)
	{
		
	}

}
}
