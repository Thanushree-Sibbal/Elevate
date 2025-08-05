package in.ac.jyothyit.statickeyword.method;

public class B {
    void show()
    {
        System.out.println("inside non show");
    }
    public static void display()
    {
        System.out.println("inside display");
    }
    public static void main(String[] args) {
        A a = new A();
        a.show();
        
        display();
    }
}
