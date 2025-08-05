package in.ac.jyothyit.elevate.corejava.looping;

public class StringLooping {
    public static void main(String[] args) {
        String colours[] = {"a","b","c"};
        //traditional loop
    for (int i =0;i<colours.length;i++)
        System.out.println(colours[i]);
    //enhanced loop
    for(String x:colours)
        System.out.println(x);
    //local variale inference
    for(var x:colours)
        System.out.println(x);
    }
    
}
