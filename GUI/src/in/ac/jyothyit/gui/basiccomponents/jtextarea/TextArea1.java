
package in.ac.jyothyit.gui.basiccomponents.jtextarea;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class TextArea1 extends JFrame{
    JPanel p;
    JTextArea ta;

    public TextArea1() {
         setTitle("Text Area 1");
        setSize(600,300);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        
        p = (JPanel)getContentPane();
        ta = new JTextArea();
        ta.setBounds(30,30,200,100);
        ta.setLineWrap(true);
        p.add(ta);
        setVisible(true);
    }
    public static void main(String[] args) {
        new TextArea1();
    }
    
    
}
