package in.ac.jyothyit.gui.basiccomponents.jlabel;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Label1 extends JFrame {
    JPanel p;
    JLabel lbl;

    public Label1() {
        setTitle("Thanu");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        p = (JPanel)getContentPane();
        p.setBackground(Color.pink);
        
        lbl = new JLabel("Name: ");
        lbl.setBounds(50,30,100,50);
        p.add(lbl);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Label1();
    }
    
    
}
