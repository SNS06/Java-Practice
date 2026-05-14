import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;


public class CountNoInArray {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int size=s.nextInt();
        int[] arr=new int[size];
        for(int i=0;i<size;i++){
            arr[i]=s.nextInt();
        }
       // countingNumber(arr);
       ArrayList<Integer>l=countingNumber(arr);
       System.out.println("the mostly occured no  in an array is:"+l);

        
    }
    static ArrayList<Integer> countingNumber(int[] arr){
        ArrayList<Integer>list=new ArrayList<>();
        //list.add(arr[0]);
        //int mostfrequent=arr[0];
        int mostoccured=0;
    
        HashMap<Integer,Integer>hm=new HashMap<>();
        for(int num:arr){
            hm.put(num,hm.getOrDefault(num,0)+1);
        }
     
          for(Map.Entry<Integer,Integer>entries:hm.entrySet()){

           /*  if(entries.getValue()>=mostoccured){
                mostfrequent=entries.getKey();
                mostoccured=entries.getValue();
            }*/
            if(entries.getValue()>=mostoccured){
              //  mostfrequent=entries.getKey();
              list.add(entries.getKey());
                mostoccured=entries.getValue();
            }


        }
       /* another way i.e.,lambda expression for better time complexity
        hm.forEach((key,value)->{
            System.out.println("key: "+key+" ,value:  "+value);

        });
        */
        

        return list;
    }
    
}
