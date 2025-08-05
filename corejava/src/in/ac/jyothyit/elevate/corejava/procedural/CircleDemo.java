package in.ac.jyothyit.elevate.corejava.procedural;

import java.util.Scanner;

public class CircleDemo {
    public static void main(String[] args) {
        int r;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the radius: ");
        r = scanner.nextInt();
        scanner.close();
        
        System.out.println("Perimeter: "+Circle.findPerimeter(r));// u can use printf exactly like in c  Syste.out.printf("%f",Circle.findArea(r));
        System.out.println("Area: "+Circle.findArea(r));
        
    }
    
}
