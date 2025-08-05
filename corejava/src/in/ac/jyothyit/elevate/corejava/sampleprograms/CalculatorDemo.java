package in.ac.jyothyit.elevate.corejava.sampleprograms;

import java.util.Scanner;

public class CalculatorDemo {
    public static void main(String[] args) {
        int n,m;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter two numbers");
        n = scanner.nextInt();
        m = scanner.nextInt();
        
        System.out.println("Sum: "+Calculator.add(n,m));
        System.out.println("Difference: "+Calculator.sub(n,m));
        System.out.println("Product: "+Calculator.mul(n,m));
        System.out.println("Qoutient: "+Calculator.divide(n,m));
        System.out.println("Remainder: "+Calculator.modulo(n,m));
    }
    
}
