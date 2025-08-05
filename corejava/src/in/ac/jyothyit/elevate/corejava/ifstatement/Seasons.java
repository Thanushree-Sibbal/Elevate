package in.ac.jyothyit.elevate.corejava.ifstatement;
public class Seasons {
    public static String getSeason(int n)
    {
        String result = null;
        if(n==1||n==10||n==11||n==12)
            result = "Winter Season";
        else if(n==2||n==3||n==4||n==5)
             result = "Summer Season";
        else if(n==6||n==7||n==8||n==9)
             result = "Rainy Season";
        return result;
    }
    
}
