package in.ac.jyothyit.elevate.corejava.fillup;

public class MultiTable {
    public static String[] getMultiTable(int n)
    {
        String[] str = new String[10];
        for(int i =1;i<=10;i++)
            str[i-1] = n+"x"+i+"="+n*i;
        return str;
    }
}
