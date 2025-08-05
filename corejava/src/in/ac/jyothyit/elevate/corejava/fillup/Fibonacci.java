package in.ac.jyothyit.elevate.corejava.fillup;
public class Fibonacci {
    public static int[] generateFibonacci(int n)
    {
        int[] series = new int[n];
        if (n > 0) series[0] = 0;
        if (n > 1) series[1] = 1;

        for (int i = 2; i < n; i++) 
            series[i] = series[i - 1] + series[i - 2];
        return series;   
    }

    public static String getFibonacci(int i) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
