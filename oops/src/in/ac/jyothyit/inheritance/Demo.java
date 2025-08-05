package in.ac.jyothyit.inheritance;

public class Demo {
    public static void main(String[] args) {
        A a = new A();
        a.show();
        B b = new B();
        b.show();
        b.display();
        A a1 = new B();
        a1.show();
        
        
    }
    
}
