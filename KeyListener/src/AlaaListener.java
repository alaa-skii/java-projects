import java.awt.event.*;
public class AlaaListener  implements KeyListener {

	@Override
    public void keyPressed(KeyEvent e) {
        System.out.println("clicker : " + e.getKeyChar());//presses=الضغط عليه
    System.out.println("de code: "+e.getKeyCode());
	}
	 @Override
	    public void keyReleased(KeyEvent e) {
	       // System.out.println("Liberer  " + e.getKeyChar());//relased=تركه
	    }

	    @Override
	    public void keyTyped(KeyEvent e) {
	        //System.out.println("ecrire " + e.getKeyChar());//typed=كنتابته
	    }
   
	
}
