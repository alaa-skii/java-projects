package miniProjectIHM;
import javax.swing.*;
import java.awt.*;
public class CommandeFrame extends JFrame {
public CommandeFrame(Panier panier)
{
	this.setBounds(80,50,1250,900);
	this.setResizable(false);
	 JPanel panel=new JPanel();
	 panel.setBackground(Color.blue);
	 CommandeurPanel commandePanel=new CommandeurPanel(panier);
	 panel.setLayout(null);
	 panel.add(commandePanel);
	 
	 JLabel prixTotale=new JLabel("le prix totale "+panier.getPrixTotaleDeAllProduits());
	 prixTotale.setBounds(540,150,180,50);
	 prixTotale.setBackground(Color.white);
	 prixTotale.setOpaque(true);
	 prixTotale.setFont(new Font("Arial",Font.BOLD,20));
	 panel.add(prixTotale);
	this.add(panel);
	this.setVisible(true);
}

}
