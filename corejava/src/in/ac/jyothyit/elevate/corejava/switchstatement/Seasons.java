package in.ac.jyothyit.elevate.corejava.switchstatement;

public class Seasons {
    public static String getSeason(int n)
    {
        String result = null;
        switch(n)
        {
            case 1:
            case 10:
            case 11:
            case 12:
                result = "Winter Season";
                break;
            case 2:
            case 3:
            case 4:
            case 5:
                result = "Summer Season";
                break;
            case 6:
            case 7:
            case 8:
            case 9:
                result = "Rainy Season";
                break;
              
    }
        return result;

    
}
}