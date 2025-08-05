package in.ac.jyothyit.elevate.corejava.arraysingledim;
public class LinearSearch {
    public static boolean search(int[] a, int key)
    {
        boolean flag = false;
        for(int i =0;i<a.length;i++)// a.length is a property not a method so do not use() i.e a.length() is not accepted
        
          if (a[i]==key)
          {
              flag = true;
               break;
          }
        return flag;
        
    }
    
}
