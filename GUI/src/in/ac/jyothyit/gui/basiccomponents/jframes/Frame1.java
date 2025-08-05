////write a program called as frame1.java
package in.ac.jyothyit.gui.basiccomponents.jframes;
import javax.swing.JFrame;//swing is library
public class Frame1 extends JFrame{//inheritance
    public Frame1()
    {
        setTitle("Frame 1");
        setVisible(true);
    }
    public static void main(String[] args) {
        new Frame1();
        
    }
    
}
