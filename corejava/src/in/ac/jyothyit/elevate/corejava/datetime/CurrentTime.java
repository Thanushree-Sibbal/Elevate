package in.ac.jyothyit.elevate.corejava.datetime;

import java.text.SimpleDateFormat;
import java.util.Date;

public class CurrentTime { 
/*s = seconds
    a - am/pm
H = hour in 24hr format
h =hour
m = minute*/

    public static String getCurrentTime(String pat)
    {
        Date date = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat(pat);
        return sdf.format(date);
    }
    
}

    
