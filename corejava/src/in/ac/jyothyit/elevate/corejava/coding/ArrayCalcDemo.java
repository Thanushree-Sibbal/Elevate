package in.ac.jyothyit.elevate.corejava.coding;
import java.util.Scanner;
public class ArrayCalcDemo {
    public static void main(String[] args) {
        int key,n;
        int[] a;
       
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the size of array: ");
        n = scanner.nextInt();
        a = new int[n];
        System.out.println("Enter the elements of array: ");
        for(int i =0; i<n;i++)
            a[i] = scanner.nextInt();
        
        scanner.close();
        ArrayCalc.bsearch(a);
        ArrayCalc.sort(a);
        System.out.println("MIN:"+a[0]+"Second min: "+a[1]+"Max:"+a[n-1]+"second Max: "+a[n-2]);
       
        
    }
    
}
