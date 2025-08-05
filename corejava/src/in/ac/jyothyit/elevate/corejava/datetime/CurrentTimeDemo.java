package in.ac.jyothyit.elevate.corejava.datetime;

public class CurrentTimeDemo {
    public static void main(String[] args) {
        System.out.println(CurrentTime.getCurrentTime("hh:mm:ss"));
        System.out.println(CurrentTime.getCurrentTime("HH:mm:ss"));
        System.out.println(CurrentTime.getCurrentTime("HH:mm:ss a"));
    }
    
}
