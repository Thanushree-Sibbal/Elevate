package in.ac.jyothyit.elevate.corejava.datetime;

import java.text.SimpleDateFormat;
import java.util.Date;

/*d=day of the month
M = month of the year
y  year
m = minute*/
public class CurrentDate {
    public static String getCurrentDate(String pat)
    {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat(pat);
        return sdf.format(date);
    }
    
}
