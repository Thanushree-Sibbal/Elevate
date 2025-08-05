package in.ac.jyothyit.elevate.corejava.switchstatement;

import java.util.Scanner;

public class SeasonsDemo {
     public static void main(String[] args) {
        int n;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter a month number: ");
        n = scanner.nextInt();
        
        System.out.println(Seasons.getSeason(n));
    }
    
}
