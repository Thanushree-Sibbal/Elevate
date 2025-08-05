package in.ac.jyothyit.elevate.corejava.arraysingledim;

import java.util.Scanner;

public class ConverterDemo {
   
    public static void main(String[] args) {
        int n;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a numer: ");
        n = scanner.nextInt();
        
        System.out.println(Converter.getWord(n));
    }
    


    
}
    

