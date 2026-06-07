package miniProjectIHM;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ProduitPanel extends JPanel{

	public ProduitPanel(Produit p,Panier panier)
	{
		
		this.setPreferredSize(new Dimension(200,300));
		this.setBackground(Color.white);
		

		JLabel photoLabel=new JLabel();
		JLabel nameLabel=new JLabel();
		JLabel prixLabel=new JLabel();
		JButton ajouterCorbeille=new JButton("ajouter dans corbeille");
		ImageIcon icon1=new ImageIcon(p.getImage());
		Image image1=icon1.getImage().getScaledInstance(200,150,Image.SCALE_SMOOTH);
		ImageIcon icon2=new ImageIcon(image1);

		photoLabel.setIcon(icon2);
		nameLabel.setText(p.getName());
		prixLabel.setText(p.getPrix()+"$");
		nameLabel.setHorizontalAlignment(JLabel.CENTER);

		nameLabel.setFont(new Font("Arial",Font.BOLD,17));
		nameLabel.setBackground(Color.LIGHT_GRAY);
		nameLabel.setOpaque(true);

		prixLabel.setFont(new Font("Arial",Font.BOLD,17));
		prixLabel.setBackground(Color.LIGHT_GRAY);
		prixLabel.setOpaque(true);

		ajouterCorbeille.setFont(new Font("Arial",Font.BOLD,17));
		ajouterCorbeille.addActionListener(new ActionListener()
				{
			@Override
		    public void actionPerformed(ActionEvent e) {
			
		
				CorbeilleCompter.incrementation();
				MarketProduits.compteur.setText(
				        Integer.toString(CorbeilleCompter.getCmpt())); // ÌÕœÀ JLabel „»«‘—…
				        //ajouter produit dans panier
				   panier.setProduitToPanier(p);
				       
						
				
			}
			
				});

		Box hBox1=Box.createHorizontalBox();
		Box hBox2=Box.createHorizontalBox();
		Box hBox3=Box.createHorizontalBox();
		Box hBox4=Box.createHorizontalBox();
		Box vBox=Box.createVerticalBox();

		hBox1.add(Box.createVerticalStrut(76));
		hBox1.add(photoLabel);
		hBox2.add(nameLabel);
		hBox3.add(prixLabel);
		hBox4.add(ajouterCorbeille);

		vBox.add(hBox1);
		vBox.add(Box.createVerticalStrut(20));
		vBox.add(hBox2);
		vBox.add(Box.createVerticalStrut(20));
		vBox.add(hBox3);
		vBox.add(Box.createVerticalStrut(20));
		vBox.add(hBox4);

		this.add(vBox);
	}
	

}
