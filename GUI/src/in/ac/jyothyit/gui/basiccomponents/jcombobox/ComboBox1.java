package in.ac.jyothyit.gui.basiccomponents.jcombobox;

import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
public class ComboBox1 extends JFrame {
    JPanel p;
    JLabel lbl;
    JComboBox comb;
    JButton submit;

    public ComboBox1() {
        setTitle("Radiobutton 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        String fruits[]={"Apple","Bannana","Orange","Grapes"};
        lbl = new JLabel("Fruits: ");
        lbl.setBounds(30,100,60,20);
        
       comb = new JComboBox(fruits);
       comb.setBounds(120,100,180,20);
       
       submit = new JButton("Submit");
       submit.setBounds(100,150,100,20);
       
       p.add(lbl);
       p.add(comb);
       p.add(submit);
       setVisible(true);
    }
    public static void main(String[] args) {
        new ComboBox1();
    }
    
    
}
