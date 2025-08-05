//write a programm to add two more properties, setDefaultClose operation , setResizable
package in.ac.jyothyit.gui.basiccomponents.jframes;

import javax.swing.JFrame;

public class Frame3 extends JFrame{

    public Frame3() {
        setTitle("Frame 3");
        setSize(500,400);
        setVisible(true);
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                
    }
    public static void main(String[] args) {
        new Frame3();
    }
    
}
