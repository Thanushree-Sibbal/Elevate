package in.ac.jyothyit.gui.basiccomponents.jcheckbox;

import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JPanel;


public class CheckBox1 extends JFrame {
JPanel p;
JCheckBox cbC,cbCPP,cbPHP,cbJava,cbPython;
    public CheckBox1() {
        setTitle("Radiobutton 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
       cbC = new JCheckBox("C");
       cbCPP = new JCheckBox("C++");
       cbPHP = new JCheckBox("PHP");
       cbJava = new JCheckBox("Java");
       cbPython = new JCheckBox("Python");
       
       cbC.setBounds(30,30,100,30);
       cbCPP.setBounds(30,60,100,30);
       cbPHP.setBounds(30,90,100,30);
       cbJava.setBounds(30,120,100,30);
       cbPython.setBounds(30,150,100,30);
       
       p.add(cbC);
       p.add(cbCPP);
       p.add(cbPHP);
       p.add(cbJava);
       p.add(cbPython);
       
       setVisible(true);
       
    }
    public static void main(String[] args) {
        new CheckBox1();
    }
    
    
}
