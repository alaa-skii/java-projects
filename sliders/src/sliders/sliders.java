package sliders;
import javax.swing.JSlider;
import java.awt.*;
import javax.swing.*;
public class sliders {

	public static void main(String[] args) {
	
		JFrame frame=new JFrame();
		frame.setLayout(new FlowLayout(FlowLayout.LEFT));
		JLabel label=new JLabel();
JPanel panel=new JPanel();
JPanel panel2=new JPanel();
panel.setPreferredSize(new Dimension(600,100));
panel.setBackground(Color.BLUE);
panel2.setPreferredSize(new Dimension(600,250));
panel2.setBackground(Color.BLACK);
JSlider slider=new JSlider(0,100,50);//minimum,max,moyenne
JSlider slider2=new JSlider();
slider2.setOrientation(SwingConstants.VERTICAL);
frame.setSize(600,600);
slider.setPreferredSize(new Dimension(400,40));
slider.setPaintTicks(true);
slider.setMinorTickSpacing(10);
//slider.setPaintTrack(true);
slider.setMajorTickSpacing(10);
//slider.setPaintLabels(true);
slider.addChangeListener(null);
label.setText("°C = "+slider.getValue());//كون نحطو هادي  وحدها تتحط اول قيمة ومتقدرش تتغير بعدها 
slider.addChangeListener(e->{
	label.setText("°C = "+slider.getValue());
});
label.setFont(new Font("MV Boli",Font.BOLD,25));
label.setForeground(Color.black);
panel.add(slider);
panel.add(label);
panel2.add(slider2);
frame.add(panel);
frame.add(panel2);
frame.setVisible(true);

	}

}
