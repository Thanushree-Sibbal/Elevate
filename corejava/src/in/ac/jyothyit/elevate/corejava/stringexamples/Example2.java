package in.ac.jyothyit.elevate.corejava.stringexamples;

import java.util.StringTokenizer;

public class Example2 {
    
    public static void main(String[] args) {
        String str ="124-9868-3546-563236";
        StringTokenizer st = new StringTokenizer(str,"-");
        while(st.hasMoreTokens())
            System.out.println(st.nextToken());
    }
    
}
    

