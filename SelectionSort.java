import java.util.*;
public class SelectionSort {
    public static void main(String[] args){
         int[] arr={100,300,234,567,2,3,1};
          selection(arr,0,arr.length-1,arr.length-1);
         System.out.println(Arrays.toString(arr));
        // Arrays.sort(a);
    }
    public static void selection(int[] arr,int r,int c,int min){
        if(r==arr.length-1){
                 return;
        }

        if(c>=r){

            if(arr[c]<arr[min]){

               selection(arr,r,c-1,c);
            }
            else{
            
             selection(arr,r,c-1,min);

            }
        }
        else{

            int temp=arr[min];
            arr[min]=arr[r];
            arr[r]=temp;
            selection(arr,r+1,arr.length-1,arr.length-1);
        }
    }
    
}
