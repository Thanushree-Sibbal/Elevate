package in.ac.jyothyit.interfaces;

public class GreetingDemo {
    public static void main(String[] args) {
        Greeting g;
        g = new Morning();
        g.greet();
        
        g = new Evening();
        g.greet();
        
        g = new Night();
        g.greet();
    }
}
