package miniProjectIHM;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class NouvelleConnexionGraphique extends JFrame{
	JPanel panel;
	JLabel success;
	JLabel nEmail;//n=nouveau
	JLabel nMtps;
	JLabel nUser;
	JTextField nEmailText;
	JTextField nMtpsText;
	JTextField nUserText;
	JButton enregistrer;
	
	
	
public NouvelleConnexionGraphique()
{

	this.setBounds(1070,150,600,600);
	this.setTitle("nouvelle connection");
	this.setLayout(null);
	this.setResizable(false);
	//panel
		panel=new JPanel();
		panel.setBackground(Color.blue);
		panel.setBounds(80,80,400,400);
		this.add(panel);
		//Labels
		nEmail=new JLabel("Email: ");
		nEmail.setForeground(Color.WHITE);
		nEmail.setFont(new Font("Arial",Font.BOLD,21));
	nMtps=new JLabel("nouvelle mot de pass: ");
	nMtps.setForeground(Color.WHITE);
	nMtps.setFont(new Font("Arial",Font.BOLD,21));
	
	nUser=new JLabel("user name: ");
	nUser.setForeground(Color.WHITE);
	nUser.setFont(new Font("Arial",Font.BOLD,21));
	
	success=new JLabel("success retourner pour la connexion");
	success.setBackground(Color.green);
	success.setOpaque(true);
	success.setBounds(0, 0, 300, 50);
	success.setForeground(Color.white);
	success.setVisible(false);
	this.add(success);
	//TextField
	nEmailText=new JTextField();
	nEmailText.setFont(new Font("Arial",Font.BOLD,15));
	nMtpsText=new JTextField();
	nMtpsText.setFont(new Font("Arial",Font.BOLD,15));
	nUserText=new JTextField();
	nUserText.setFont(new Font("Arial",Font.BOLD,15));
	//Button
	enregistrer=new JButton("enregistrer");
	enregistrer.addActionListener(new ActionListener()
			{
				@Override
				public void actionPerformed(ActionEvent e) {
					String nEmailEnter=nEmailText.getText();
					String nUserEnter=nUserText.getText();
					String nMtpsEnter=nMtpsText.getText();
					if( nEmailEnter.isEmpty()||nUserEnter.isEmpty()||nMtpsEnter.isEmpty())//is empty <=>le champ.length=0
					{
						System.out.println("complet l'enregistrement");
						JOptionPane.showMessageDialog(panel,"complet l'enregistrement","warning",JOptionPane.WARNING_MESSAGE);
					}
					else {
					 System.out.println("success");
					 ClientBDD cBDD=new ClientBDD();
					 cBDD.nouvelleConnection(nEmailEnter,nUserEnter,nMtpsEnter);
					 success.setVisible(true);
					}
					
				}
		
			});
	//Box
	Box hBox1=Box.createHorizontalBox();
	hBox1.add(nEmail);
	hBox1.add(Box.createHorizontalStrut(100));
	nEmailText.setPreferredSize(new Dimension(150,30));
	nEmailText.setMaximumSize(nEmailText.getPreferredSize());
	hBox1.add(nEmailText);
	Box hBox2=Box.createHorizontalBox();
	hBox2.add(nMtps);
	hBox2.add(Box.createHorizontalStrut(10));
	nMtpsText.setPreferredSize(new Dimension(150,30));
	nMtpsText.setMaximumSize(nMtpsText.getPreferredSize());
	hBox2.add(nMtpsText);
	Box hBox3=Box.createHorizontalBox();
	hBox3.add(nUser);
	hBox3.add(Box.createHorizontalStrut(50));
	nUserText.setPreferredSize(new Dimension(150,30));
	nUserText.setMaximumSize(nUserText.getPreferredSize());
	hBox3.add(nUserText);
	Box hBox4=Box.createHorizontalBox();
	hBox4.add(Box.createHorizontalStrut(50));
	hBox4.add(enregistrer);
	
	Box vBox=Box.createVerticalBox();
	vBox.add(Box.createVerticalStrut(80));
	vBox.add(hBox1);
	vBox.add(Box.createVerticalStrut(60));
	vBox.add(hBox2);
	vBox.add(Box.createVerticalStrut(60));
	vBox.add(hBox3);
	vBox.add(Box.createVerticalStrut(60));
	vBox.add(hBox4);
	
	panel.add(vBox);
	
	this.setVisible(true);	
}

}
