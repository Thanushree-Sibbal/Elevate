package in.ac.jyothyit.elevate.corejava.datetime;

public class CurrentDateDemo {
    public static void main(String[] args) {
        System.out.println(CurrentDate.getCurrentDate("dd-MM-yyyy"));
        System.out.println(CurrentDate.getCurrentDate("dd-MMM-yyyy"));
        System.out.println(CurrentDate.getCurrentDate("dd-MMMM-yyyy"));
        System.out.println(CurrentDate.getCurrentDate("MM-dd-yyyy"));
    }
    
}
