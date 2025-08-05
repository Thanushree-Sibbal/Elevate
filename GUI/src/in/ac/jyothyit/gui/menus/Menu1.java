package in.ac.jyothyit.gui.menus;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;

public class Menu1 extends JFrame{
    JPanel p;
    JMenuBar menuBar;
    JMenu file;
    JMenu view;
    JMenu edit;
    JMenu help;

    public Menu1() {
        setTitle("Menu 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        p.setBackground(Color.pink);
        menuBar = new JMenuBar();
        setJMenuBar(menuBar);
        file = new JMenu("File");
        edit = new JMenu("Edit");
        view = new JMenu("View");
        help = new JMenu("Help");
        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(view);
        menuBar.add(help);
        
        //p.add(menuBar); panel shld not be used for menuar , put it to frame directly (ecause in the panel there will be a lank line on top )
        
        setVisible(true);
    }
    public static void main(String[] args) {
        new Menu1();
    }
    
}
