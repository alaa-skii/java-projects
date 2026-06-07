package miniProjectIHM;
import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
public class PanierFrame extends JFrame{
	ArrayList<Produit> produitsChoisir;
	JPanel panel;
	JLabel prixTotaleLabel;
	JButton resetPrix;
	JButton acheter;
	public PanierFrame(Panier panier)
	{//
	JPanel panelDePrix=new JPanel();
     prixTotaleLabel=new JLabel();
	prixTotaleLabel.setForeground(Color.green);
    prixTotaleLabel.setFont(new Font("Arial",Font.BOLD,19));
	prixTotaleLabel.setOpaque(true);
	panelDePrix.setPreferredSize(new Dimension(250,70));
 resetPrix=new JButton("rerset prix");
 acheter=new JButton("acheter");
 acheter.addActionListener(e->
 {
CommandeFrame acheterConfirmation =new CommandeFrame(panier);
 });
	panelDePrix.add(resetPrix);
	panelDePrix.add(acheter);
	panelDePrix.add(prixTotaleLabel);
	
	//int prix=panier.getPrixTotaleDeAllProduits();
	//prixTotaleLabel.setText(Integer.toString(prix));
	//
		this.setTitle("la panier");
		this.setBounds(1230, 50, 710, 900);
		
		this.setResizable(false);
		//panel background
		panel=new JPanel();
		panel.setBackground(Color.blue);
		panel.setLayout(new FlowLayout(FlowLayout.LEFT,0,40));
		//panel of chaque produit
		produitsChoisir=panier.getProduitsChoisir();
		for(int i=0;i<panier.getProduitsChoisir().size();i++)
		{
			Produit p=produitsChoisir.get(i);
			PanierPanel panierPanel=new PanierPanel(p,panier,prixTotaleLabel,resetPrix);
			panel.add(panierPanel);
		}
		panel.add(panelDePrix);
		
		this.add(panel);
		this.setVisible(true);
	}

	

}
