package in.ac.jyothyit.gui.basicapps;

import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Increment extends JFrame implements ActionListener{
    JPanel p;
    JButton btnIncrement;
    JLabel lblResult;

    public Increment() {
        setTitle("PasswordFeild1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.pink);
        btnIncrement = new JButton("Increment");
        btnIncrement.setBounds(50,30,120,30);
        lblResult = new JLabel("0");
        lblResult.setBounds(110,90,60,30);
        p.add(btnIncrement);
        p.add(lblResult);
          
        btnIncrement.addActionListener(this);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Increment();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
       String s =lblResult.getText();
       int n = Integer.parseInt(s);
       n++;
       lblResult.setText(n+"");
    }
    
    
}
