package in.ac.jyothyit.gui.basiccomponents.passwordfield;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JPasswordField;


public class PasswordField1 extends JFrame{
    JPanel p;
    JPasswordField pwd;

    public PasswordField1() {
        setTitle("PasswordFeild1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.pink);
        
        pwd = new JPasswordField();
        pwd.setBounds(50,30,120,30);
        pwd.setEchoChar('*');//We can set any character to appear there. default is rounded solid circle
        
        p.add(pwd);
        setVisible(true);
    }
    public static void main(String[] args) {
        new PasswordField1();
    }
    
    
} 