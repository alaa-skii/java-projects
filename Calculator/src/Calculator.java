import java.awt.*;
import javax.swing.border.*;
import javax.swing.*;
import java.awt.event.*;
public class Calculator implements ActionListener {
	ImageIcon image;
	int i;
	String operator;
	double num1;
	double num2;
	double resultat;
	JFrame frame;
	JPanel panel;
	JButton[] numbersButton=new JButton[10];
	JButton[] operationButton=new JButton[7];
	JButton addButton,subButton,multButton,divButton,equalButton,acButton,doubleButton;
	JTextField text;
	public Calculator(){
		image=new ImageIcon("calc.jpg");
		frame=new JFrame();
		frame.setIconImage(image.getImage());
		frame.setBounds(500,100,400,650);
	//	frame.setResizable(false);
		frame.setLayout(null);
		text=new JTextField();
		text.setBounds(10,0,350,60);
		text.setFocusable(false);
		text.setEditable(false);
		frame.add(text);
		panel=new JPanel();
		
		panel.setBounds(10,80,350,500);
		panel.setLayout(new GridLayout(4,4,10,30));
		panel.setBorder(BorderFactory.createLineBorder(Color.BLACK,1));
		frame.add(panel);
		addButton=new JButton("+");
		subButton=new JButton("-");
		multButton=new JButton("*");
		divButton=new JButton("/");
		equalButton=new JButton("=");
		acButton=new JButton("AC");
		doubleButton=new JButton(".");
		operationButton[0]=addButton;
		operationButton[1]=subButton;
		operationButton[2]=multButton;
		operationButton[3]=divButton;
		operationButton[4]=equalButton;
		operationButton[5]=acButton;
		operationButton[6]=doubleButton;
		
		for(i=0;i<10;i++)
		{
			numbersButton[i]=new JButton(String.valueOf(i));
			numbersButton[i].addActionListener(this);
			
			
		}
		for(i=0;i<7;i++)
		{
			operationButton[i].addActionListener(this);
		}
		panel.add(numbersButton[1]);
		panel.add(numbersButton[2]);
		panel.add(numbersButton[3]);
		panel.add(operationButton[0]/*or addButton*/);
		panel.add(numbersButton[4]);
		panel.add(numbersButton[5]);
		panel.add(numbersButton[6]);
		panel.add(subButton);
		panel.add(numbersButton[7]);
		panel.add(numbersButton[8]);
		panel.add(numbersButton[9]);
		panel.add(multButton);
		panel.add(acButton);
		panel.add(numbersButton[0]);
		panel.add(doubleButton);
		panel.add(equalButton);
		
	
		
		
		
		
		
		
		frame.setVisible(true);
	}
	
	public static void main(String[]args)
	{
		new Calculator();
	}
	@Override
	public void actionPerformed(ActionEvent e)
	{
		if(e.getSource()==acButton)
		{
			text.setText("");
		}
		for(i=0;i<10;i++)
		{
			if(e.getSource()==numbersButton[i])
			text.setText(text.getText()+String.valueOf(i));
		}
		if(e.getSource()==addButton)
		{
			num1=Double.parseDouble(text.getText());
			operator="+";
			text.setText("");
		}
		if(e.getSource()==subButton)
		{
			num1=Double.parseDouble(text.getText());
			operator="-";
			text.setText("");
		}
		if(e.getSource()==multButton)
		{
			num1=Double.parseDouble(text.getText());
			operator="*";
			text.setText("");
		}
		if(e.getSource()==divButton)
		{
			num1=Double.parseDouble(text.getText());
			operator="/";
			text.setText("");
		}
		if(e.getSource()==doubleButton)
		{
			text.setText(text.getText()+".");
		}
		if(e.getSource()==equalButton)
		{
			num2=Double.parseDouble(text.getText());
			text.setText("");
			switch (operator){
			case "+":resultat=num1+num2;
			break;
			case "-":resultat=num1-num2;
			break;
			case "*":resultat=num1*num2;
			break;
			case "/":resultat=num1/num2;
			break;
			}
			text.setText(String.valueOf(resultat));
		}
		
	}
}