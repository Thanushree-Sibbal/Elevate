package in.ac.jyothyit.elevate.corejava.recursion;
import in.ac.jyothyit.elevate.corejava.fillup.Fibonacci;
import java.util.Scanner;

public class FibonacciDemo {
    public static void main(String[] args) {
        int n;
        
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the length of series: ");
        n = scanner.nextInt();
        scanner.close();
        
        System.out.println("Fibonacci series is: ");
        for (int i = 0; i < n; i++)
            System.out.print(Fibonacci.getFibonacci(i) + " "); 
}
    
}
