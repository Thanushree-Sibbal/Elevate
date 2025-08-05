package in.ac.jyothyit.elevate.corejava.iteration;

public class Factorial {
    public static int findFac(int n)
    {
        int fac=1;
        
        for(int i =1;i<=n;i++)
            fac*=i;
        return fac;
    }
}
