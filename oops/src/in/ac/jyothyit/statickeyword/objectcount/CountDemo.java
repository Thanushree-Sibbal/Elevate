package in.ac.jyothyit.statickeyword.objectcount;

public class CountDemo {
    static int count =0;
    public CountDemo()
    {
        count++;
        System.out.println(count);
    }
    public static void main(String[] args) {
        CountDemo c1 = new CountDemo();
        CountDemo c2 = new CountDemo();
        CountDemo c3 = new CountDemo();
        
    }
}
//if count is static the output is 1,2,3 because memory is allocated in the method area
//if count is not static then the output is 1,1,1 because memory is allocated in heap
