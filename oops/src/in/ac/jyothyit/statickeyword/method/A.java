package in.ac.jyothyit.statickeyword.method;

public class A {
    static int i;//initialization support is availale for static var
    int j;
    public static void main(String[] args) {//main is static it can access only static var, not others. for that we have to create an object and then call on it
        System.out.println(i);
        A a = new A();
        System.out.println(a.j);
    }
    // static var should not be inside a method
    void show(){
       // static int i;
    }
}
