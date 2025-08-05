package in.ac.jyothyit.elevate.corejava.procedural;

import java.util.Scanner;

public class TriangleDemo {
    public static void main(String[] args) {
        int a,b,c;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter 3 sides of triangle: ");
        a = scanner.nextInt();
        b = scanner.nextInt();
        c = scanner.nextInt();
        scanner.close();
        
        System.out.println("Perimeter: "+Triangle.findPerimeter(a, b, c));
        System.out.println("Arear: "+Triangle.findArea(a, b, c));
    }
}
