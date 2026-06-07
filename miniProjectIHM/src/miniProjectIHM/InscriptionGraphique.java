package miniProjectIHM;
import javax.swing.*;
import java.sql.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class InscriptionGraphique extends JFrame{
	protected static final String InscriptionGraphique = null;
	Client c;
	//graphic
	JLabel email;
	JLabel mtps;
	JLabel oublier;
	JTextField emailText;
	JTextField mtpsText;
	JButton connecter;
	JButton nouveauCompte;
	JPanel panel;
public InscriptionGraphique()
{
	//bdd
	ClientBDD cBDD=new ClientBDD();
	//frame
	this.setTitle("connection");
	this.setBounds(450,150,600,600);
	this.setLayout(null);
	this.setResizable(false);
	
	//panel
	panel=new JPanel();
	panel.setBackground(Color.blue);
	panel.setBounds(80,80,400,400);
	this.add(panel);
	//Label
	email=new JLabel("Email: ");
	email.setForeground(Color.WHITE);
	email.setFont(new Font("Arial",Font.BOLD,21));
	
	mtps=new JLabel("Mot de pass: ");
	mtps.setForeground(Color.WHITE);
	mtps.setFont(new Font("Arial",Font.BOLD,21));
	
	oublier=new JLabel("mot de pass ou email oublier ");
	oublier.setBounds(0, 0, 300, 50);
	oublier.setBackground(Color.red);
	oublier.setOpaque(true);
	oublier.setForeground(Color.white);
	oublier.setVisible(false);
	this.add(oublier);
	
	//TextField
	emailText=new JTextField();
	emailText.setFont(new Font("Arial",Font.BOLD,15));
	mtpsText=new JPasswordField();
	mtpsText.setFont(new Font("Arial",Font.BOLD,15));
	//Buttons
	connecter=new JButton("conecter");
	nouveauCompte=new JButton("creer nouveau compte");
	connecter.addActionListener(new ActionListener() {

		@Override
		public void actionPerformed(ActionEvent e) {
			String emailEntrer=emailText.getText();
			String mtpsEntrer=mtpsText.getText();
			 c=new Client(emailEntrer,mtpsEntrer);
			//ClientBDD cBDD=new ClientBDD();
			boolean test=cBDD.connexion(c);
			if(test==true)
			{
				System.out.println("bienvenu");
				MarketProduits mp=new MarketProduits(c);
				InscriptionGraphique.this.dispose();//pour this du frame pas du actionListener
			}
			else {
				oublier.setVisible(true);
				System.out.println("creer un cmpt stp");
			}
		}
		
	});
	nouveauCompte.addActionListener(new ActionListener()
			{
		@Override
		public void actionPerformed(ActionEvent e1)
		{
			//////////////////////////
			NouvelleConnexionGraphique ncg=new NouvelleConnexionGraphique();
			
		}
			});
	//Boxes
	Box hBox1=Box.createHorizontalBox();
	hBox1.add(email);
	hBox1.add(Box.createHorizontalStrut(90));
	emailText.setPreferredSize(new Dimension(150,30));
	emailText.setMaximumSize(emailText.getPreferredSize());
	hBox1.add(emailText);
	Box hBox2=Box.createHorizontalBox();
	hBox2.add(mtps);
	hBox2.add(Box.createHorizontalStrut(50));
	mtpsText.setPreferredSize(new Dimension(150,30));
	mtpsText.setMaximumSize(mtpsText.getPreferredSize());
	hBox2.add(mtpsText);
	Box hBox3=Box.createHorizontalBox();
	hBox3.add(nouveauCompte);
	hBox3.add(Box.createHorizontalStrut(150));
	hBox3.add(connecter);
	Box vBox=Box.createVerticalBox();
	vBox.add(Box.createVerticalStrut(100));
	vBox.add(hBox1);
	vBox.add(Box.createVerticalStrut(60));
	vBox.add(hBox2);
	vBox.add(Box.createVerticalStrut(60));
	vBox.add(hBox3);
	panel.add(vBox);
	
	
	this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	this.setVisible(true);
}
}
