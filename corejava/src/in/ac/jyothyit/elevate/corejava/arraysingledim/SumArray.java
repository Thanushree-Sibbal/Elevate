package in.ac.jyothyit.elevate.corejava.arraysingledim;

public class SumArray {
    public static int findSum(int[] a)
    {
        int sum =0;
        int n= a.length;
        for(int i = 0;i<n;i++)
            sum +=a[i];
        return sum;
    }
}
