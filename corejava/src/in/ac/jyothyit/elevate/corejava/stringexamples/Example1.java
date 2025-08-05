package in.ac.jyothyit.elevate.corejava.stringexamples;

import java.util.StringTokenizer;//used to split into tokens 

public class Example1 {
    public static void main(String[] args) {
        String str ="I am learning Java";
        StringTokenizer st = new StringTokenizer(str);//space is the default delimieter
        while(st.hasMoreTokens())
            System.out.println(st.nextToken());
    }
    
}

