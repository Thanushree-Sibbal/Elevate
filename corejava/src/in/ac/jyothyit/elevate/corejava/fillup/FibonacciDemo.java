package in.ac.jyothyit.elevate.corejava.fillup;

import java.util.Scanner;

public class FibonacciDemo {
    public static void main(String[] args) {
        int n;
        
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the length of series: ");
        n = scanner.nextInt();
        scanner.close();
        
        int[] fibonacciSeries = Fibonacci.generateFibonacci(n);
        
        System.out.println("Fibonacci series is: ");
        for (int num : fibonacciSeries) 
            System.out.print(num + " "); 
}
}
