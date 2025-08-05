package in.ac.jyothyit.interfaces;

public class Demo {
    public static void main(String[] args) {
        I1Impl i = new I1Impl();
        i.show();
        // another way to do
        I1 i1 = new I1Impl();
        i.show();
    }
    
}
// write an interface called as greeting which has the method called as greet.
// write the classes morning,evening,night which implements the greeting interface
// demonstrate the concept of dynamic polymorphism