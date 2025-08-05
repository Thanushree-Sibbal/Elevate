//write java rogram Frame2 with size (500,400)
package in.ac.jyothyit.gui.basiccomponents.jframes;

import java.awt.HeadlessException;
import javax.swing.JFrame;

public class Frame2 extends JFrame {

    public Frame2(){
        setTitle("Frame 2");
        setSize(500,400);
        setVisible(true);
    }
    public static void main(String[] args) {
        new Frame2();
    }
    
}
