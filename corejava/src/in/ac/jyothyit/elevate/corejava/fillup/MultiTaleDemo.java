
package in.ac.jyothyit.elevate.corejava.fillup;

import in.ac.jyothyit.elevate.corejava.fillup.MultiTable;
import java.util.Scanner;

public class MultiTaleDemo {
    public static void main(String[] args) {
        int n;
        
        Scanner scanner = new Scanner(System.in);
        System.out.println("enter number: ");
        n = scanner.nextInt();
        scanner.close();
        
        String[] s = MultiTable.getMultiTable(n);
        
        for(String x : s)
           System.out.println(x); 
        
            
        
                
    }
    
}
