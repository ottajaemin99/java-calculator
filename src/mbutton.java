import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

public class mbutton extends JButton{
	 public mbutton(String text) {
	        super(text);
	        
	        setContentAreaFilled(false);
	        setFocusPainted(false);
	        setBorderPainted(false);
	        setOpaque(false);
	        
	        setMargin(new Insets(0, 0, 0, 0));
	        setFont(getFont().deriveFont(12.0f));
	    }
	 
	 protected void paintComponent(Graphics g) {
	        if (getModel().isPressed()) {
	            Graphics2D g2 = (Graphics2D) g.create();

	            g2.setColor(Color.LIGHT_GRAY);
	            g2.fillRoundRect(
	                0, 0,
	                getWidth(),
	                getHeight(),
	                10, 10
	            );

	            g2.dispose();
	        }

	        super.paintComponent(g);
	    }
}
