import java.awt.*;
import javax.swing.*;
import java.awt.event.*;
public class Electre1 {
	JFrame frame;
	JPanel panel;
	JPanel panel2;//resultat
	JLabel label;//title
	JLabel label1;
	JLabel label2;
	JLabel label3;
	JLabel label4;
	JLabel result;
	JButton button;
	JTextField textField1;
	JTextField textField2;
	JTextField textField3;
	JTextField textField4;
	int font=30;//de perfermence 
	int labels_width=400;
	
	double[][]perfermences= {
			{12,10,9,3},
			{10,10,12,5},
			{8,8,8,2}
		
	};
	 double[]poids=new double[4];//cette facon de 4 entre array pour attendre une nombre maximal par letulisateur
double[][]concordance=new double[3][3];
double[][]discordance=new double[3][3];
String[]noms= {"Egypt:charm Echeikh","Bechar:Taghit","Kenya:lac Victoria"};
	 double c=0.7;//al3ataba le seuils
	 double d=0.4;//al3ataba le seuils
	 public Electre1()
{
	frame=new JFrame();
	frame.setTitle("aide_decission");
	frame.setSize(new Dimension(1600,900));
	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	frame.setLayout(null);
	//panel
	panel=new JPanel();
	panel.setBounds(0, 0, 1100, 900);
	panel.setBackground(Color.GREEN);
	panel.setLayout(null);
	frame.add(panel);
	//labels
	label=new JLabel("entrer le nombre defini votre choix et le degrée de l'importance entre elles :");
	label.setBackground(Color.gray);
	label.setBounds(0,0, 1100, 100);
	label.setOpaque(true);
	label.setFont(new Font("arial",Font.BOLD,font));
	label.setForeground(Color.blue);
	panel.add(label);
	
	label1=new JLabel("nombre de sites a visiter");
	label1.setBackground(Color.green);
	label1.setBounds(0, 100, labels_width, 100);
	label1.setOpaque(true);
	label1.setFont(new Font("arial",Font.BOLD,font));
	panel.add(label1);
	
	label2=new JLabel("qualité restauration");
	label2.setBackground(Color.green);
	label2.setBounds(0,200, labels_width, 100);
	label2.setOpaque(true);
	label2.setFont(new Font("arial",Font.BOLD,font));
	panel.add(label2);
	
	label3=new JLabel("qualité Hébergement");
	label3.setBackground(Color.green);
	label3.setBounds(0,300, labels_width, 100);
	label3.setOpaque(true);
	label3.setFont(new Font("arial",Font.BOLD,font));
	panel.add(label3);
	
	label4=new JLabel("possibilité du Shoping");
	label4.setBackground(Color.green);
	label4.setBounds(0,400, labels_width, 100);
	label4.setOpaque(true);
	label4.setFont(new Font("arial",Font.BOLD,font));
	panel.add(label4);
	//textField
	
	textField1=new JTextField();
	textField2=new JTextField();
	textField3=new JTextField();
	textField4=new JTextField();
	
	textField1.setBounds(labels_width+50,110,100,100);
	textField2.setBounds(labels_width+50,210,100,100);
	textField3.setBounds(labels_width+50,310,100,100);
	textField4.setBounds(labels_width+50,410,100,100);
	
	textField1.setFont(new Font("arial",Font.BOLD,font));
	textField2.setFont(new Font("arial",Font.BOLD,font));
	textField3.setFont(new Font("arial",Font.BOLD,font));
	textField4.setFont(new Font("arial",Font.BOLD,font));
	
	panel.add(textField1);
	panel.add(textField2);
	panel.add(textField3);
	panel.add(textField4);
	
	//button
	button=new JButton("analyser");
	button.setFont(new Font("arial",Font.BOLD,font));
	button.setBounds(300, 600, 300, 100);
	button.setBackground(Color.BLUE);
	button.setForeground(Color.white);
	button.addActionListener(new ActionListener()
			{

				@Override
				public void actionPerformed(ActionEvent e) {
					
					poids[0]=Double.parseDouble(textField1.getText());
					poids[1]=Double.parseDouble(textField2.getText());
					poids[2]=Double.parseDouble(textField3.getText());
					poids[3]=Double.parseDouble(textField4.getText());
					
					//le calcule
					for(int i=0;i<perfermences.length;i++)
					{
						for(int j=0;j<perfermences.length;j++)
						{
							if(i==j)
							{
								concordance[i][j]=0;
						    }
							else {
								double somme=0;
							for(int k=0;k<poids.length;k++)//k=caracteristique
							{
								if(perfermences[i][k]>=perfermences[j][k])
								{
									somme=somme+poids[k];
								}
							}
								double sommePoids=0;
								for(int w=0;w<poids.length;w++)
								{
									sommePoids=sommePoids+poids[w];
								}	
							
							concordance[i][j]=somme/sommePoids;
							
						         }
							
						}
					}
					//la discordance
					
					for(int i=0;i<perfermences.length;i++)
					{
						for(int j=0;j<perfermences.length;j++)
						{
							if(i==j)
							{
								discordance [i][j]=0;
							}
							else {
							double max=0;
								for(int k=0;k<poids.length;k++)
								{
									if(perfermences[i][k]<perfermences[j][k])
									{
										if((perfermences[j][k]-perfermences[i][k])>max)
										{
											max=perfermences[j][k]-perfermences[i][k];
										}
									}
								}
								//
								double maxValue=0;
								double minValue=0;
								
									for(int m=0;m<perfermences.length;m++)
									{
										for(int n=0;n<poids.length;n++)
										{
											if(perfermences[m][n]>maxValue)
											{
												maxValue=perfermences[m][n];
											}
											if(perfermences[m][n]<minValue)
											{
												minValue=perfermences[m][n];
											}
										}
									}
								discordance[i][j]=(max)/(maxValue-minValue);
							     }
						}
					}
					//la surclasses
					boolean [][] surclasement=new boolean[perfermences.length][perfermences.length];
					for(int i=0;i<perfermences.length;i++)
					{
						for(int j=0;j<perfermences.length;j++)
						{
							if((concordance[i][j]>=c)&&(discordance[i][j]<=d))
							{
								surclasement[i][j]=true;//pour l'afichage
							}
							else {
								surclasement[i][j]=false;
							}
						}
					}
					///////////////////////////////le meilleur choix
					int[] force = new int[perfermences.length];

					for(int i = 0; i < perfermences.length; i++){
					    for(int j = 0; j < perfermences.length; j++){
					        if(i != j && surclasement[i][j]){
					            force[i]++; // i íÝæÞ j
					        }
					    }
					}

					// ÇÎÊíÇÑ ÃÝÖá ÈÏíá
					
					int meilleur = 0; // ÃÝÖá ÈÏíá
					for(int i = 1; i < force.length; i++) {
					    if(force[i] > force[meilleur]) { // äÞÇÑä ÇáÞíã
					        meilleur = i;
					    }
					}
					System.out.println("le meilleur est " + noms[meilleur]);
					result.setText(noms[meilleur]);
					
				//lafin
					
				}
		
			}
			);
	panel.add(button);
	
	//panel2 resultat
	panel2=new JPanel();
	panel2.setBackground(Color.blue);
	panel2.setBounds(1100,0,500,900);
	panel2.setLayout(null);
	frame.add(panel2);
	//label result 
	result=new JLabel();
	result.setFont(new Font("arial",Font.BOLD,font));
	result.setForeground(Color.white);
result.setBounds(5,300,600,200);
	panel2.add(result);
	
	frame.setVisible(true);
	
}
	public static void main(String[] args) {
		new Electre1();
	}

}
