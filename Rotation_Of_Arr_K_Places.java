import java.util.Arrays;

public class Rotation_Of_Arr_K_Places{
    public static void main(String[] args){
        int[] a={1,2,3,4,5,6,7};
        rotate(a,3);
    }
     public static void rotate(int[] nums, int k) {
       //this is left rotated array
       /* int n=nums.length;
         int sub=k;

         while(sub>n)
            sub=sub-n;

         int[] temp=new int[sub];
         for(int i=0;i<sub;i++)
             temp[i]=nums[i];

          for(int i=0;i<n-sub;i++){
            nums[i]=nums[i+sub];
          }
          
          int j=0;
          for(int i=n-sub;i<n;i++){
            nums[i]=temp[j++];
          }
          */
          //Right-rotated array
           
        /* int n=nums.length;
         int sub=k;

         while(sub>n)
            sub=sub-n;
         
         int[] temp=new int[sub];
         int j=0;
         for(int i=n-sub;i<n;i++)
            temp[j++]=nums[i];

         for(int i=n-sub-1;i>=0;i--)
            nums[--n]=nums[i];
          
        j=0;
         for(int i=0;i<n;i++)
            if(j<sub)
              nums[i]=temp[j++];    
              */

         //The easiest appraoch is simply reversig the array and based on k again reverseing array
         // Left-Rotation of Array
         //            0 1 2 3 4 5 6
         //i.e, arr = [1,2,3,4,5,6,7] k = 2 here we will reverse the array and then
         //        0 1 2 3 4 5 6
         // arr = [7,6,5,4,3,2,1] here we will reverse the part 0 to n-k-1 i.e.,part[7,6,5,4,3]
         // then we got arr = [3,4,5,6,7,2,1] and also reverse from n-k to n-1 ie., part [2,1]
         //then the array will be arr = [3,4,5,6,7,1,2] i.e., left rotation os array   
         //Right - rotation of Array
         //            0 1 2 3 4 5 6
         //i.e, arr = [1,2,3,4,5,6,7] k = 2 here we will reverse the array and then
         //        0 1 2 3 4 5 6
         // arr = [7,6,5,4,3,2,1] here we will reverse the part 0 to k-1 i.e.,part [7,6]
         // then we got arr = [6,7,5,4,3,2,1] and also reverse from k to n-1 ie., part [5,4,3,2,1]
         //then the array will be arr = [6,7,1,2,3,4,5] i.e., right rotation os array   
          int n=nums.length;
         int sub=k;

         while(sub>n)
            sub=sub-n;
         
        
        reverse(0,n-1,nums);
        reverse(0,sub-1,nums);
        reverse(sub,n-1,nums);
        System.out.println(Arrays.toString(nums));
    }

    public static void reverse(int start,int end,int[] arr){

        while(start<=end){

            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;
        }
    }
    
}
