package in.ac.jyothyit.elevate.corejava.varargs;

public class Sum {
    public static int sum(int...a)// the parameter is internally taken as int[] a
    {
        int total =0;
        for(int i =0;i<a.length;i++)
            total+=a[i];
        return total;
    }
    public static void main(String[] args) {
        System.out.println(sum(1));// int[1]
        System.out.println(sum(1,2));//int[1,2]
        System.out.println(sum(1,2,3));//int[1,2,3]
         System.out.println(sum(1,2,3,4,5));//int[1,2,3,4,5]
    }
}
