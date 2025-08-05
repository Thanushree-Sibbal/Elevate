package in.ac.jyothyit.gui.table;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

public class Table2 extends JFrame {
    JScrollPane sp;
    JPanel p;
    JTable table;
    DefaultTableModel model;// it is used to perform operations on tale which is not possible without it.

    public Table2() {
         setTitle("Text Area 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        String[] columnName ={"USN","NAME","GENDER","AGE"};
        Object[][] data = {{"CS101","John","M",20},
                            {"CS102","JOSEPH","M",22},
                            {"CS103","THANU","F",20},
                            {"CS104","SASHA","F",19},
                            {"CS101","John","M",20},
                            {"CS102","JOSEPH","M",22},
                            {"CS103","THANU","F",20},
                            {"CS104","SASHA","F",19},
                            {"CS101","John","M",20},
                            {"CS102","JOSEPH","M",22},
                            {"CS103","THANU","F",20},
                            {"CS104","SASHA","F",19},
                            {"CS101","John","M",20},
                            {"CS102","JOSEPH","M",22},
                            {"CS103","THANU","F",20},
                            {"CS104","SASHA","F",19}};
        
        model = new DefaultTableModel(data,columnName);
        
        table = new JTable(model);
        p = (JPanel)getContentPane();
        sp = new JScrollPane(table);
        sp.setBounds(30,30,300,150);
        p.add(sp);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Table2();
    }
    
    
}
//write a GUI PROGRAM caled as WelcomeForm.java