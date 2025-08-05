
package in.ac.jyothyit.gui.basiccomponents.jframes;

import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Frame5 extends JFrame {
    JPanel p;
    public Frame5() {
        setSize(500,400);
        setVisible(true);
        setTitle("Frame 5");
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        p= (JPanel)getContentPane();
        p.setBackground(Color.red);
        
        ImageIcon icon = new ImageIcon("C:/Users/Admin/Downloads/apple.jpeg");
        setIconImage(icon.getImage());
    }
    public static void main(String[] args) {
        new Frame5();
    }
    
    
    
}
