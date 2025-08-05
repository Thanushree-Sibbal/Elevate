
package in.ac.jyothyit.gui.table;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class SelectRow extends JFrame{
    JScrollPane sp;
    JPanel p;
    JTable table;
    JLabel lblUSN,lblName,lblGender,lblAge;
    DefaultTableModel model;
    JTextField txtUSN, txtName, txtGender,txtAge;

    public SelectRow() {
        setTitle("Select Row 1");
        setSize(1000,1000);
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
        lblUSN = new JLabel("USN");
        lblName = new JLabel("Name");
        lblGender = new JLabel("Gender");
        lblAge = new JLabel("Age");
        
        lblUSN.setBounds(30,320,80,20); 
        lblName.setBounds(30,360,80,20);
        lblGender.setBounds(30,400,80,20);
        lblAge.setBounds(30,440,80,20);
        
        txtUSN = new JTextField();
        txtName = new JTextField();
        txtGender = new JTextField();
        txtAge = new JTextField();
        
        txtUSN.setBounds(90,320,80,20);
        txtName.setBounds(90,360,80,20); 
        txtGender.setBounds(90,400,80,20); 
        txtAge.setBounds(90,440,80,20);
        
        p.add(lblUSN);
        p.add(lblName);
        p.add(lblGender);
        p.add(lblAge);
        p.add(txtUSN);
        p.add(txtName);
        p.add(txtGender);
        p.add(txtAge);
        
        table.addMouseListener(new MouseAdapter(){
        public void mouseClicked(MouseEvent e){
            int rowIndex = table.getSelectedRow();
            String usn = (String) model.getValueAt(rowIndex, 0);
            String name = (String) model.getValueAt(rowIndex, 1);
            String gender = (String) model.getValueAt(rowIndex, 2);
            int age =(int) model.getValueAt(rowIndex,3);
                    
            txtUSN.setText(usn);
            txtName.setText(name);
            txtGender.setText(gender);
            txtAge.setText(age+"");
            
        }
        
    });
         
       setVisible(true);  
        
        
    }
    public static void main(String[] args) {
        new SelectRow();
    }
    
}
