package in.ac.jyothyit.elevate.corejava.ifstatement;

public class Converter {
    public static String getWord(int n)
    {
        String result = null;
        if(n==0)
            result="Zero";
        else if (n==1)
            result="One";
        else if (n==2)
            result="Two";
        else if (n==3)
            result="Three";
        else if (n==4)
            result="Four";
        else if (n==5)
            result="Five";
        else if (n==6)
            result="Six";
        else if (n==7)
            result="Seven";
        else if (n==8)
            result="Eight";
        else if (n==9)
            result="Nine";
        return result;
        }
    
}
