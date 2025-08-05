package in.ac.jyothyit.statickeyword.block;
public class A {
    static //this block is used to print something before main itself
    //we can have more than 1 static blocks in a class
    //the first block executes, and then next static block 
    //all static blocs are executed before main block
    {
     
        System.out.println("inside static block");
    }
    static
    {
        System.out.println("2nd static block");
    }
    public static void main(String[] args) 
    {
        System.out.println("Inside main");
    }
    
}
