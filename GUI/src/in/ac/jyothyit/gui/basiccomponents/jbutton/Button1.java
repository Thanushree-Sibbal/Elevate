package in.ac.jyothyit.gui.basiccomponents.jbutton;


import java.awt.Color;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Button1 extends JFrame{
    JPanel p;
    JButton btn;
    public Button1() {
        setTitle("Thanu");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.red);
        btn = new JButton("Submit");
        btn.setBounds(200,30,120,30);
        p.add(btn);
         ImageIcon icon = new ImageIcon("C:/Users/Admin/Downloads/apple.jpeg");
        setIconImage(icon.getImage());
        setVisible(true);
    }
    public static void main(String[] args) {
        new Button1();
    }
        
    }
    
    
