
package in.ac.jyothyit.gui.basiccomponents.jradiobutton;

import java.awt.Color;
import javax.swing.ButtonGroup;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JRadioButton;

public class Radiobutton1 extends JFrame{
    JPanel p;
    JRadioButton rbMale,rbFemale;

    public Radiobutton1() {
        setTitle("Radiobutton 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        rbMale = new JRadioButton("male");
        rbFemale = new JRadioButton("Female");
        ButtonGroup genderGroup = new ButtonGroup();
        genderGroup.add(rbMale);
        genderGroup.add(rbFemale);
        rbMale.setBounds(30,30,100,30);
        rbFemale.setBounds(130,30,100,30);
        p.add(rbMale);
        p.add(rbFemale);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Radiobutton1();
    }
    
    
}
