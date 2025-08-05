package in.ac.jyothyit.elevate.corejava.looping;



public class IntLooping {
    public static void main(String[] args) {
        int a[]={1,2,3,4,5};
    //traditional loop
    for (int i =0;i<a.length;i++)
        System.out.println(a[i]);
    //enhanced loop
    for(int x:a)
        System.out.println(x);
    //local variale inference
    for(var x:a)
        System.out.println(x);
        
    } 
}
