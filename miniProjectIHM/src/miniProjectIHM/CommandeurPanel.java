package miniProjectIHM;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class CommandeurPanel extends JPanel {
	JLabel nom;
	JLabel prenom;
	JLabel tel;
	JLabel adresse;
	JTextField nomText;
	JTextField prenomText;
	JTextField telText;
	JTextField adresseText;
	JButton confirmer;
	String [] livraison= {"yalidie","zr.express","world.express"};
	JComboBox<String>comboBox;
	String  selectedLivraison;
public CommandeurPanel (Panier panier)
{
	this.setBounds(5,20,500,300);
	this.setBackground(Color.white);
	//labels
	nom=new JLabel("nom");
	prenom=new JLabel("prenom");
	tel=new JLabel("num de telephone");
	adresse=new JLabel("adresse");
	//textFields
	nomText=new JTextField();
	nomText.setPreferredSize(new Dimension(150,30));
	nomText.setMaximumSize(nomText.getPreferredSize());
	prenomText=new JTextField();
	prenomText.setPreferredSize(new Dimension(150,30));
	prenomText.setMaximumSize(prenomText.getPreferredSize());
	telText=new JTextField();
	telText.setPreferredSize(new Dimension(150,30));
	telText.setMaximumSize(telText.getPreferredSize());
	adresseText=new JTextField();
	adresseText.setPreferredSize(new Dimension(150,30));
	adresseText.setMaximumSize(adresseText.getPreferredSize());
	//livraison
	comboBox=new JComboBox<>(livraison);
	comboBox.addActionListener(e->{
		  selectedLivraison=(String)comboBox.getSelectedItem();
	});
	//button
	confirmer=new JButton("confirmer");
	confirmer.addActionListener(e->{
		int a=JOptionPane.showConfirmDialog(null,"confirmer la commande","confirmation",JOptionPane.OK_CANCEL_OPTION);
		System.out.println(a);
		if(a==0)
		{

		String nomU=nomText.getText();
		String prenomU=prenomText.getText();
		String telU=telText.getText();
		String adresseU=adresseText.getText();
		if(nomU.isEmpty()||prenomU.isEmpty()||telU.isEmpty()||adresseU.isEmpty())
		{
			JOptionPane.showMessageDialog(null,"champ vide","error",JOptionPane.ERROR_MESSAGE);
		}
		else {
			
			
			Commandeur commandeur=new Commandeur(nomU,prenomU,telU,adresseU);
			CommandeurBDD cmndeurBDD=new CommandeurBDD();
			cmndeurBDD.commandeurBDD(commandeur);
			Commande commande=new Commande(cmndeurBDD.getId(commandeur),panier.getPrixTotaleDeAllProduits(),selectedLivraison);
			CommandeBDD cmndBDD=new CommandeBDD();
			cmndBDD.addCommande(commande);
			
			CommandesProduitsBDD cpBDD = new CommandesProduitsBDD();
			int id_commande=cmndBDD.getId(commande);
			ArrayList<Produit>produitsChoisir=panier.getProduitsChoisir();
			for(int i=0;i<produitsChoisir.size();i++)
			{
				Produit p=produitsChoisir.get(i);
				int id_produit=p.getId();
				int quantity=panier.getNbrq();
				int totaleQuantity=panier.getTotaleQuantity();
				CommandesProduits cp=new CommandesProduits(id_produit,id_commande,quantity,totaleQuantity);
				cpBDD.ajouter(cp);
				
			}
			
			
			JOptionPane.showMessageDialog(null,"la commande est en cours de traitement ....","success!",JOptionPane.INFORMATION_MESSAGE);
		}
		
		
	}	
	}
	);
	//boxe
Box hBox1=Box.createHorizontalBox();
hBox1.add(nom);
hBox1.add(Box.createHorizontalStrut(20));
hBox1.add(nomText);
Box hBox2=Box.createHorizontalBox();
hBox2.add(prenom);
hBox2.add(Box.createHorizontalStrut(20));
hBox2.add(prenomText);
Box hBox3=Box.createHorizontalBox();
hBox3.add(tel);
hBox3.add(Box.createHorizontalStrut(20));
hBox3.add(telText);
Box hBox4=Box.createHorizontalBox();
hBox4.add(adresse);
hBox4.add(Box.createHorizontalStrut(20));
hBox4.add(adresseText);
Box hBox5=Box.createHorizontalBox();
hBox5.add(comboBox);
hBox4.add(Box.createHorizontalStrut(35));
hBox5.add(confirmer);
Box vBox=Box.createVerticalBox();
vBox.add(Box.createVerticalStrut(30));
vBox.add(hBox1);
vBox.add(Box.createVerticalStrut(30));
vBox.add(hBox2);
vBox.add(Box.createVerticalStrut(30));
vBox.add(hBox3);
vBox.add(Box.createVerticalStrut(30));
vBox.add(hBox4);
vBox.add(Box.createVerticalStrut(10));
vBox.add(hBox5);

this.add(vBox);
}
}
