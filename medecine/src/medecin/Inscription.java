package medecin;
import java.sql.*;
import java.util.Scanner;
public class Inscription {

	public static void main(String[] args) throws SQLException, ClassNotFoundException {
		
String url=("jdbc:ucanaccess://D:/connection.accdb");
Connection con=DriverManager.getConnection(url);//fl php n5dmo b mysqli hna b drivermannager
Statement st=con.createStatement();
System.out.println("entrer pour la connexion un numero :");
System.out.println("1:connexion   //  2:nouvelle connexion");
Scanner scan=new Scanner(System.in);
int a=scan.nextInt();
scan.nextLine();
if(a==2)
{
	System.out.println("entrer votre email: ");
	String email=scan.nextLine();
	System.out.println("entrer votre password: ");
	String password=scan.nextLine();
//ResultSet res=st.executeQuery("SELECT....");      //       SELECT
st.executeUpdate("INSERT INTO connection(Email,password) VALUES('"+email+"','"+password+"')");//query seulement en select//mtrj3sh 9ima 3la hadi m7tinalhash var de type ResultSet//'entre chaine caractere' "'entre varible String'" 21 entre non et "+age"entre numero
System.out.println("DONE succes");
}
else if(a==1)
{
	System.out.println("entrer votre email :");
	String emaille= scan.nextLine();
	System.out.println("entrer votre password :");
	String mtpsse=scan.nextLine();
	ResultSet res=st.executeQuery("SELECT * FROM connection ");
	boolean test=false;
	
	while(res.next())////next pass a next Row return false and stop boucle when read final row//next()<=>fetch_assoc() en php هي دالة تُحرّك مؤشر القراءة للسجل التالي (السطر التالي من النتائج)
	{
		String mail=res.getString("Email");//getString dalat 9iraat nosos t9ra nas li da5al email satr lwl kon ja ra9m twli getInt("age")//bsh tjbdlk m tableau kima tabl[""] f php 
		String mtps=res.getString("password");//password t3 bdd jadwl
		if(mail.equals(emaille)&&mtps.equals(mtpsse))//dans java en numero faire toujour == et String faire .equal()
		{
			test=true;
			break;
		}
		
		
	}
	if(test==false)
	{
		System.out.println("failed");
	}
	else {
		System.out.println("succes");
		System.out.println("entrer votre choix stp : ");
		System.out.println("1:enregistrer une patient");
		System.out.println("2:affichet les patient ");
		System.out.println("3:create ordonance");
		System.out.println("4:affiche ordonance");
		System.out.println("5:bilan");
		System.out.println("6:afficher bilan de le patient");
		System.out.println("7:certificat");
		System.out.println("8:afficher la certificat");
		System.out.println("9:historique de patient");
		int choix=scan.nextInt();
		scan.nextLine();
		if(choix==1)
		{
			System.out.println("entrer le nom");
			String nom=scan.nextLine();
			System.out.println("entrer le prenom");
			String prenom=scan.nextLine();
			System.out.println("entrer age");
			int age=scan.nextInt();
			System.out.println("entrer l'adresse");
			String adresse=scan.nextLine();
			scan.nextLine();
			System.out.println("entrer le sex");
			String sex=scan.nextLine();
			System.out.println("entrer le num de telephone");
			int numt=scan.nextInt();
			st.executeUpdate("INSERT INTO patient(nom,prenom,age,adresse,sexe,numPhone) VALUES('"+nom+"','"+prenom+"',"+age+",'"+adresse+"','"+sex+"',"+numt+")");
			System.out.println("success");
		}
		else if(choix==2)
		{
			ResultSet resultat=st.executeQuery("SELECT * FROM patient ");
			
			while(resultat.next())
			{
				int id=resultat.getInt("id_patient");
				 String nom=resultat.getString("nom");
				 String prenom=resultat.getString("prenom");
				 int age=resultat.getInt("age");
				 String adr=resultat.getString("adresse");
				 String sex=resultat.getString("sexe");
				 int num=resultat.getInt("numPhone");
				 System.out.println("le patient num: "+id+" le nom est : "+nom+" le prenom est "+prenom+" l'age est "+age+" l'adresse est "+adr+" le sex est: "+sex+" le num telephone est est : "+num);
				 
			}
		}
		else if(choix==3)
		{
			System.out.println("entere le numero du patient ");
			int nump=scan.nextInt();
			scan.nextLine();
			System.out.println("entrer la date: ");
		String date=scan.nextLine();
		
		
			System.out.println("entrer le traitement: ");
			String trait=scan.nextLine();
			
			st.executeUpdate("INSERT INTO ordonance(id_patient,date,traitement) VALUES("+nump+",'"+date+"','"+trait+"')");
			System.out.println("success");
		}
		else if(choix==4)
		{
			System.out.println("entrer le num patient");
			int p=scan.nextInt();
			ResultSet re=st.executeQuery("SELECT * FROM ordonance WHERE id_patient= "+p);
			while(re.next())
			{
				int ordan=re.getInt("id_ord");
				int num=re.getInt("id_patient");
				String date=re.getString("date");
				String trait=re.getString("traitement");
				System.out.println("ordanance "+ordan+ " le patient num "+num+" dans la date "+date+" le tritement :"+trait);
				
			}
		}
		else if(choix==5)
		{
			System.out.println("entrer le numero de patient :");
			int pat=scan.nextInt();
			scan.nextLine();
			System.out.println("entrer la date :");
			String date=scan.nextLine();
			System.out.println("entrer la resultat du teste :");
			String r=scan.nextLine();
			st.executeUpdate("INSERT INTO bilan (id_patient,date,resultat) VALUES("+pat+",'"+date+"','"+r+"')");
			System.out.println("success");
		}
		else if(choix==6)
		{
			System.out.println("entrer le num patient");
			int p=scan.nextInt();
			ResultSet ri=st.executeQuery("SELECT * FROM bilan WHERE id_patient= "+p);
			while(ri.next())
			{
				int b=ri.getInt("id_bilan");
				int pa=ri.getInt("id_patient");
				String date=ri.getString("date");
				String re=ri.getString("resultat");
				System.out.println("la bilan numero: "+b+" de patient num "+pa+" dans la date "+date+" la resultat est : "+re);
			}
		}
		else if(choix==7)
		{
			System.out.println("entrer le num de patient: ");
			int p =scan.nextInt();
			scan.nextLine();
		   System.out.println("entrer la date");
		   String date=scan.nextLine();
		   System.out.println("entrer le temp de repose en jours:");
		   int t=scan.nextInt();
		   scan.nextLine();
		   System.out.println("entrer le type de  maladie ");
		   String d=scan.nextLine();
		   st.executeUpdate("INSERT INTO certificat (id_patient,date,temp,descrip) VALUES("+p+",'"+date+"',"+t+",'"+d+"')");
			System.out.println("succes");
		}
		else if(choix==8)
		{
			System.out.println("entrer le num patient");
			int pat=scan.nextInt();
			ResultSet ree=st.executeQuery("SELECT * FROM certificat where id_patient= "+pat);
			while(ree.next())
			{
				int p=ree.getInt("id_patient");
				String date=ree.getString("date");
						int t=ree.getInt("temp");
						String d=ree.getString("descrip");
				System.out.println("le patient numero: "+p+" dans la date: "+date+" il est repose "+t+" jour ");
				System.out.println("la description:"+d);
			}
		}
		else if(choix==9)
		{
			System.out.println("entrer le numero  patient ");
			int p=scan.nextInt();
			scan.nextLine();
			ResultSet ro=st.executeQuery("SELECT patient.nom,patient.prenom,patient.age,ordonance.traitement,bilan.resultat FROM patient , ordonance , bilan " +"WHERE patient.id_patient = ordonance.id_patient " 
					+ "AND patient.id_patient = bilan.id_patient " 
					+ "AND patient.id_patient = " + p);
 
					                                    
					while(ro.next())
					{
						
						
							String nom=ro.getString("nom");
							String prenom=ro.getString("prenom");
							int age=ro.getInt("age");
							String traitement=ro.getString("traitement");
									String resultat=ro.getString("resultat");
									System.out.println(nom+ ", "+prenom+" , "+age+" de maladie: "+resultat+" avec traitement: "+traitement);
						}
					}
		}
		}
	



	}
	

}
