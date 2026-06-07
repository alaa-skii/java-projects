package miniProjectIHM;
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
import java.util.ArrayList;
public class MarketProduits extends JFrame {
	JLabel userName;
	JLabel titl;
	
	JButton corbeille;
	JPanel menu;
	JPanel help;
	JPanel produitsMarket;
	
	static JLabel compteur;//»Â–Â «·ÿ—Ìﬁ… Ì„ﬂ‰ ·√Ì ﬂ·«”  «·Ê’Ê· ≈·ÌÂ „»«‘—… ” « Ìﬂ
	JPanel corbeilleAndCompteur;
	
public MarketProduits(Client c)
{
	//frame
	this.setTitle("E-MARKET");
this.setBounds(90,50,1250,900);
this.setLayout(new BorderLayout());
this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//panels du window all
menu=new JPanel();
menu.setBackground(Color.black);
produitsMarket=new JPanel();
produitsMarket.setBackground(Color.blue);
help=new JPanel();
help.setBackground(Color.black);
menu.setPreferredSize(new Dimension(600,70));
help.setPreferredSize(new Dimension(600,100));
this.add(produitsMarket,BorderLayout.CENTER);
this.add(menu,BorderLayout.NORTH);
this.add(help,BorderLayout.SOUTH);
//titl page
titl=new JLabel("informatique magasin");
titl.setFont(new Font("Arial",Font.BOLD,20));
titl.setForeground(Color.orange);
//userName
userName=new JLabel("Bonjour mr "+c.getUser());
userName.setFont(new Font("Arial",Font.PLAIN,17));
userName.setForeground(Color.white);
//corbeille
ImageIcon icon=new ImageIcon("shopping-cart.png");
Image img = icon.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
icon = new ImageIcon(img);

Panier panier=new Panier();
corbeille=new JButton();
corbeille.setIcon(icon);
corbeille.addActionListener(new ActionListener()
		{

			@Override
			public void actionPerformed(ActionEvent e) {
				PanierFrame pf=new PanierFrame(panier);
				
			}
	
		});
//corbeille and label compteur
corbeilleAndCompteur=new JPanel();
compteur=new JLabel("0");
compteur.setForeground(Color.white);
compteur.setFont(new Font("Arial",Font.BOLD,18));
Box hBox2=Box.createHorizontalBox();
hBox2.add(compteur);
hBox2.add(Box.createHorizontalStrut(10));
hBox2.add(corbeille);
corbeilleAndCompteur.add(hBox2);
corbeilleAndCompteur.setBackground(Color.black);
corbeilleAndCompteur.setForeground(Color.white);

//menu
Box hBox=Box.createHorizontalBox();

hBox.add(userName);
hBox.add(Box.createHorizontalStrut(360));
hBox.add(titl);
hBox.add(Box.createHorizontalStrut(400));
hBox.add(corbeilleAndCompteur);
menu.add(hBox);
//help
help.setLayout(new GridLayout(2,2));
JLabel helpLeft1=new JLabel("mon information et contactes :");
helpLeft1.setForeground(Color.yellow);

helpLeft1.setFont(new Font("Arial",Font.PLAIN,18));
helpLeft1.setPreferredSize(new Dimension(600,100));

JLabel helpLeft2=new JLabel("num tel:0781864573");
helpLeft2.setForeground(Color.yellow);


JLabel helpRight1=new JLabel("adrees: alger-skikda");
helpRight1.setForeground(Color.yellow);
JLabel helpRight2=new JLabel("Email:alaadz142@gmail.com                     facebook:Alaa Ski");
helpRight2.setForeground(Color.yellow);


help.add(helpLeft1);
help.add(helpRight1);
help.add(helpLeft2);
help.add(helpRight2);

//produits
//1seul produit demo
produitsMarket.setLayout(new FlowLayout(FlowLayout.LEFT,40,40));

ProduitBDD pBDD=new ProduitBDD();

//pBDD.getAllProduits();
ArrayList<Produit>AllProduitsBDD=pBDD.getAllProduits();//«·«—«Ì  ” ⁄„· ›ﬁÿ ·⁄—÷ «·„‰ Ã«  · ÕœÌœ produits.size()
for(int i=0;i<AllProduitsBDD.size();i++)
{
	Produit p=AllProduitsBDD.get(i);
	ProduitPanel pp=new ProduitPanel(p,panier);
	produitsMarket.add(pp);
}


//
/*CorbeilleCompter cc=new CorbeilleCompter();
String cmpt=Integer.toString(cc.getCmpt());
compteur.setText(cmpt);*/
this.setVisible(true);

}

}
