package in.ac.jyothyit.elevate.corejava.sampleprograms;

import java.util.Scanner;

public class MaximumDemo {
    public static void main(String[] args) {
        int m,n;//section 1(declaration)
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter two numbers: ");//section 2(reads inputs)
        m = scanner.nextInt();
        n = scanner.nextInt();
        scanner.close();
        
        System.out.println(Maximum.findMax(m, n));//section 3(display the output)
    }
    
}
