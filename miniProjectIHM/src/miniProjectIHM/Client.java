package miniProjectIHM;

public class Client {
private String user;
private String email;
private String mtps;
public Client(String emailEntrer,String mtpsEntrer)
{
	this.email=emailEntrer;
	this.mtps=mtpsEntrer;
}
public String getEmail()
{
	return email;
}
public String getMtps()
{
	return mtps;
}
public String getUser()
{
	return user;
}
public void setUser(String userBDD)
{
	user=userBDD;
}

}
