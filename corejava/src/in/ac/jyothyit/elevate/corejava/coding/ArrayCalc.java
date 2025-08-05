package in.ac.jyothyit.elevate.corejava.coding;

public class ArrayCalc {

    public static void bsearch(int[] a) {
        boolean flag = false;
        for (int i = 0; i < a.length; i++) {// a.length is a property not a method so do not use() i.e a.length() is not accepted
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j]) {
                    flag = true;
                    break;
                }
            }
        }
        if (flag) {
            System.out.println("Duplicate found! invalid Array");
        }
    }

    

    public static void sort(int[] a) {
        int n = a.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (a[j] < a[minIndex]) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                int temp = a[i];
                a[i] = a[minIndex];
                a[minIndex]=a[i];
            }
        }
       

    }
}
