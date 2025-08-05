//set the background colour
package in.ac.jyothyit.gui.basiccomponents.jframes;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Frame4 extends JFrame{
    JPanel p;

    public Frame4() {
        setVisible(true);
        setTitle("Frame 4");
        setResizable(false);
        setSize(500,400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.orange); 
    }
    public static void main(String[] args) {
        new Frame4();
    }
    
}
