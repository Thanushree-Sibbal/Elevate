
package in.ac.jyothyit.elevate.corejava.recursion;

public class Factorial {
     public static int findFac(int n)
    {
        if(n>=0)//(n!=0)
            return n*findFac(n-1);
        else
            return 1;
    }
    
}
