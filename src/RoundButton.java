import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class RoundButton extends JButton{

	  public RoundButton(String text) {
	        super(text);
	        
	        setContentAreaFilled(false);
	        setFocusPainted(false);
	        setBorderPainted(false);
	        setOpaque(false);
	    }
	  
	  protected void paintComponent(Graphics g) {
	        Graphics2D g2 = (Graphics2D) g.create();
	        
	        if (getModel().isPressed()) {
	            g2.setColor(getBackground().darker());
	        } 
	        else {
	            g2.setColor(getBackground());
	        }
	        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 20, 20);
	        g2.dispose();
	        super.paintComponent(g);
	    }
	    
}
