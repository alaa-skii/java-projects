package miniProjectIHM;
import java.awt.*;
import java.util.*;
import java.awt.event.*;
import javax.swing.*;
public class PanierPanel extends JPanel {
	 JLabel prixDeQuantity;
	 int prixTotale=0;
	  int totalQuantity;
	 
public PanierPanel(Produit p,Panier panier,JLabel prixTotaleLabel,JButton resetPrix)
{
	
	this.setBackground(Color.white);
	this.setPreferredSize(new Dimension(690,150));
	//image
	ImageIcon icon1=new ImageIcon(p.getImage());
	Image photo=icon1.getImage().getScaledInstance(200,150,Image.SCALE_SMOOTH);
	ImageIcon icon=new ImageIcon(photo);
     JLabel image=new JLabel();
     image.setIcon(icon);
     //name
     JLabel name=new JLabel("name : "+p.getName());
     name.setFont(new Font("Arial",Font.BOLD,15));
     //prix
     JLabel prix=new JLabel("prix : "+p.getPrix()+" $");
     prix.setFont(new Font("Arial",Font.BOLD,15));
     //quantity champ
     JTextField quantity=new JTextField();
     quantity.setPreferredSize(new Dimension(30,30));
     //entrer la quantity
     JLabel enterQuantity=new JLabel("entre quantity");
     enterQuantity.setFont(new Font("Arial",Font.PLAIN,15));
     //buttons add
     JButton confirmerQuantity=new JButton("confirmer quantity");
     confirmerQuantity.addActionListener(new ActionListener()
    		 {

				@Override
				public void actionPerformed(ActionEvent e) {
					//calculerQuantity
				     String prixString=p.getPrix();
				     int nbrp=Integer.parseInt(prixString);
				     String quantityString=quantity.getText();
				   int  nbrq=Integer.parseInt(quantityString);
				      totalQuantity=nbrp*nbrq;
				     String totalQuantityString=Integer.toString(totalQuantity);
				     prixDeQuantity.setText(totalQuantityString+"$");
					
				     panier.setProduitSelectedInformation(p, nbrq, totalQuantity);
				}
    	 
    		 });
     JButton ajouterATotal=new JButton("ajouter le produit");
     ajouterATotal.addActionListener(new ActionListener()
    		 {
				@Override
				public void actionPerformed(ActionEvent e) {
				
					prixTotale=totalQuantity;
					panier.setPrixTotalDeProduit(prixTotale);
					prixTotaleLabel.setText("la prix totale : "+(panier.getPrixTotaleDeAllProduits())+"$");
				}
    	 
    		 });
     resetPrix.addActionListener(e->{
    	 panier.resetPrixTotale();
    	 prixTotaleLabel.setText("0 $");
     });
     //prix de quantity
      prixDeQuantity=new JLabel();
      prixDeQuantity.setForeground(Color.red);
     
     
     //Box
     Box hBox1=Box.createHorizontalBox();
     Box hBox2=Box.createHorizontalBox();
     Box hBox3=Box.createHorizontalBox();
     Box hBox4=Box.createHorizontalBox();
     Box vBox1=Box.createVerticalBox();
     Box vBox2=Box.createVerticalBox();
     Box vBox3=Box.createVerticalBox();
     Box vBox4=Box.createVerticalBox();
     Box hBox5=Box.createHorizontalBox();
     Box hBox6=Box.createHorizontalBox();
     Box hBox7=Box.createHorizontalBox();
     Box hBox8=Box.createHorizontalBox();
     
     hBox6.add(confirmerQuantity);
     hBox7.add(ajouterATotal);
     hBox8.add(prixDeQuantity);
     
     vBox4.add(hBox8);
     vBox4.add(hBox6);
     vBox4.add(Box.createVerticalStrut(30));
     vBox4.add(hBox7);
     
     hBox5.add(enterQuantity);
     hBox5.add(quantity);
     vBox3.add(Box.createVerticalStrut(10));
     vBox3.add(hBox5);

hBox1.add(image);
hBox2.add(name);
hBox3.add(prix);
vBox1.add(hBox1);
vBox2.add(hBox2);

vBox2.add(hBox3);
hBox4.add(vBox1);
hBox4.add(Box.createHorizontalStrut(20));
hBox4.add(vBox2);
hBox4.add(Box.createHorizontalStrut(40));
hBox4.add(vBox3);
hBox4.add(Box.createHorizontalStrut(20));
hBox4.add(vBox4);

     
     
     this.add(hBox4);
     
}
}
