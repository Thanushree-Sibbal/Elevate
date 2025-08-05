package in.ac.jyothyit.elevate.corejava.arraysingledim;

import java.util.Scanner;

public class LinearSearchDemo {
    public static void main(String[] args) {
        int key,n;
        int[] a;
        boolean b;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        n = scanner.nextInt();
        a = new int[n];
        System.out.println("Enter the elements of array: ");
        for(int i =0; i<n;i++)
            a[i] = scanner.nextInt();
        System.out.println("Enter the key: ");
        key = scanner.nextInt();
        scanner.close();
        
        b = LinearSearch.search(a, key);
        if (b==true)
            System.out.println("Key found");
        else
            System.out.println("Key not found");
        
    }
    
}
