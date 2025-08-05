package in.ac.jyothyit.gui.menus;

import java.awt.Color;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JSeparator;

public class Menu4 extends JFrame{
    JPanel p;
    JMenuBar menuBar;
    JMenu file,view,edit,help,print;
    JMenuItem new1, open,close,exit,cut,paste,copy,find,replace,potrait,landscape;
    JSeparator separator;

    public Menu4() {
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
        print = new JMenu("Print");
        new1 = new JMenuItem("New");
        close = new JMenuItem("Close");
        open = new JMenuItem("Open");
        exit = new JMenuItem("Exit");
        cut = new JMenuItem("Cut");
        paste = new JMenuItem("Paste");
        copy = new JMenuItem("Copy");
        find = new JMenuItem("Find");
        replace = new JMenuItem("Replace");
        potrait = new JMenuItem("Potrait");
        landscape = new JMenuItem("Landscape");
        separator = new JSeparator();
        menuBar.add(file);
        menuBar.add(edit);
        menuBar.add(view);
        menuBar.add(help);
        file.add(new1);
        file.add(open);
        file.add(close);
        file.addSeparator();//file.add(separator); should create multiple oects to be used multiple times. not feasable
        file.add(print);
        file.addSeparator();
        file.add(exit);
        //p.add(menuBar); panel shld not be used for menuar , put it to frame directly (ecause in the panel there will be a lank line on top )
        edit.add(cut);
        edit.add(paste);
        edit.add(copy);
        
        edit.add(separator);
        edit.add(find);
        edit.add(replace);
        
        print.add(potrait);
        print.add(landscape);
        
        setVisible(true);
    }
    public static void main(String[] args) {
        new Menu4();
    }
    
}
