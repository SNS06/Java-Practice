import java.util.HashMap;
import java.util.Map;

public class HighestOccured_SmallerElem {
    public static void main(String[] args) {

        int[] arr={4,4,5,5,3,3,1};
        System.out.println(mostFrequentElement(arr));
        //here we need to find the highest frequency of smaller elem such as [2,2,3,3,1] here 2 & 3 have same freq=2 but the 
        //smaller value b/w them is 2 so we print as 2
    }
    public static int mostFrequentElement(int[] nums) {
     
      int min_elem=0;
      int max_freq=0;
      int elem=0;
      HashMap<Integer,Integer>hmap=new HashMap<>();

      for(int i:nums)
        hmap.put(i,hmap.getOrDefault(i,0)+1);

      for(Map.Entry<Integer,Integer>entry:hmap.entrySet()){
        //instead of finding the key and value everytime we store in an variable
               int key=entry.getKey();
               int val=entry.getValue();

               //if the value is greater then the max_freq then assign the freq and elem to that key and val
               if(val>max_freq){
                   max_freq=val;
                   min_elem=key;
               }
               //in some cases the freq will be equal b/w them we need to choose the smaller value
               else if(val==max_freq){
                  if(key<min_elem)
                     min_elem=key;
               }
      }

      return min_elem;
    }
}
