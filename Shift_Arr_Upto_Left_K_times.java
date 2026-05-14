import java.util.Arrays;

public class Shift_Arr_Upto_Left_K_times {
     public static void main(String[] args) {
        int[] arr={6,5,3,2,6,23,5};
        System.out.println(Arrays.toString(func(arr,7)));
    }

    public static int[] func(int[] nums, int k) {
        /* 
    int n = arr.length;
    if (k <= 0 || k >= n) return new int[]{};
    int[] temp=new int[k];
    for(int i=0;i<k;i++){
        temp[i]=arr[i];
    }
    for (int i = 0; i < n - k; i++) {
        arr[i] = arr[i + k];
    }
     int j=0;
    for (int i = n - k; i < n; i++) {
        if(j<k)
           arr[i] = temp[j++]; // optional: fill with 0s
        else 
          arr[i]=0;
    }
   return arr;
   */
   //here for the value of k greater then the array size we gonna use it
         
        int n=nums.length;
        if(n==k){
            return nums;
        }
        if(k<=0){
            System.out.println("Enter positive k value");
            return new int[]{};
        }
        int sub=k;
        while(sub>n){
            sub=sub-n;
        }
        
        int[] temp=new int[sub];
        for(int i=0;i<sub;i++){
             temp[i]=nums[i];
        }

        for(int i=0;i<n-sub;i++){
            nums[i]=nums[i+sub];
        }
        
        int j=0;
        for(int i=n-sub;i<n;i++){
            if(j<k)
              nums[i]=temp[j++];
            else
              nums[i]=0;
        }
        
        return nums;
        
    }

}
