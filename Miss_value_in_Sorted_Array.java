import java.util.Arrays;
public class Miss_value_in_Sorted_Array{
    public static void main(String[] args){
        int[] a={3,1,2,3,0,5,4,6,8,10,7};
        System.out.println(func(a));
    }
    static int func(int[] arr){
        Arrays.sort(arr);
        for(int i=0;i<arr.length;i++){
           if(i==0&&arr[i]!=0){
            return 0;
           }
           if(i>0&&arr[i]==arr[i-1]){
            continue;
           }
           if(i>0&&arr[i]!=arr[i-1]+1){
            return arr[i-1]+1;
          
           }
           else{
            
            continue;
           }
        }
        return -1;
    }
}
