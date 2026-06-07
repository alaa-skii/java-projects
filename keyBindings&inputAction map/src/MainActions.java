import java.awt.*;
import javax.swing.*;
public class MainActions {

	public static void main(String[] args) {
	
		new Game();//or le code en main seulement:
		/*import javax.swing.*;
		import java.awt.*;
		import java.awt.event.*;

		public class GameMain {
		    public static void main(String[] args) {
		        JFrame frame = new JFrame();
		        frame.setSize(600, 600);
		        frame.setLayout(null);

		        JLabel label = new JLabel();
		        label.setBounds(50, 50, 100, 100);
		        label.setBackground(Color.green);
		        label.setOpaque(true);

		        frame.add(label);
		        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		        frame.setVisible(true);

		        // --- هنا أنشأنا Action مباشرة بدون كلاصات خارجية
		        Action moveUp = new AbstractAction() {
		            public void actionPerformed(ActionEvent e) {
		                label.setLocation(label.getX(), label.getY() - 10);
		            }
		        };

		        Action moveDown = new AbstractAction() {
		            public void actionPerformed(ActionEvent e) {
		                label.setLocation(label.getX(), label.getY() + 10);
		            }
		        };

		        Action moveLeft = new AbstractAction() {
		            public void actionPerformed(ActionEvent e) {
		                label.setLocation(label.getX() - 10, label.getY());
		            }
		        };

		        Action moveRight = new AbstractAction() {
		            public void actionPerformed(ActionEvent e) {
		                label.setLocation(label.getX() + 10, label.getY());
		            }
		        };

		        // --- ربط المفاتيح بالإجراءات
		        InputMap inputMap = label.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
		        ActionMap actionMap = label.getActionMap();

		        inputMap.put(KeyStroke.getKeyStroke("Z"), "up");
		        actionMap.put("up", moveUp);

		        inputMap.put(KeyStroke.getKeyStroke("S"), "down");
		        actionMap.put("down", moveDown);

		        inputMap.put(KeyStroke.getKeyStroke("Q"), "left");
		        actionMap.put("left", moveLeft);

		        inputMap.put(KeyStroke.getKeyStroke("D"), "right");
		        actionMap.put("right", moveRight);
		    }
		}*/

	}

}
