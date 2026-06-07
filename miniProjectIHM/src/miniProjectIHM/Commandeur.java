package miniProjectIHM;

public class Commandeur {
private String nomU;
private String prenomU;
private String telU;
private String adresseU;
public Commandeur(String nomU,String prenomU,String telU,String adresseU)
{
	this.nomU=nomU;
	this.prenomU=prenomU;
	this.telU=telU;
	this.adresseU=adresseU;
}
public String getNom()
{
	return nomU;
}
public String getPrenom()
{
	return prenomU;
}
public String getAdresse()
{
	return adresseU;
}
public String getTel()
{
	return telU;
}
}
