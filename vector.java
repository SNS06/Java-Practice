import java.util.Vector;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
class vector{
    public static void main(String[] args) {
         Vector<Integer>v=new Vector<Integer>();
        v.add(23);
        v.add(56);
        v.add(67);
        v.remove(1);
        System.out.println("vector elements are:"+v);
        if(v.contains(23)){
            System.out.println("vector contains 23.");
        }
        ArrayList<Integer>a=new ArrayList<>();
        a.addAll(v);
        a.add(100);
        a.remove(0);
        v.add(234);
        System.out.println("index of 67 is:"+Collections.binarySearch(a,67));
        System.out.println("array list elements are:"+a);
        
        
    }
   
}