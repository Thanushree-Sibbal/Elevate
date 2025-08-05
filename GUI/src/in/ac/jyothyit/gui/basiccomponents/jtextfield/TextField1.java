package in.ac.jyothyit.gui.basiccomponents.jtextfield;


import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class TextField1 extends JFrame{
    JPanel p;
    JTextField txt;

    public TextField1() {
        setTitle("TextFeild1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.pink);
        txt = new JTextField();
        txt.setBounds(50,30,100,30);
        
        p.add(txt);
        setVisible(true);
    }
    public static void main(String[] args) {
        new TextField1();
    }
    
}
