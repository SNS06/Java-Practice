import java.util.Arrays;

class Sort012{
    public static void main(String[] args){
        int[] array={2,0,0,1,0,2,2,1,0,1};
        sort012(array);
    }
    // Function to sort an array of 0s, 1s, and 2s
    //it is Dutch National Flag algorithm
    // in this we  have the key principles of Algorithm
    // 3 parts ----
    /* [0..left-1]    → all 0s  
       [left..mid-1]  → all 1s  
       [mid..right]   → unknown  
       [right+1..n-1] → all 2s

     *  so we move the middle pointer from 0 to end and if the mid is 0 then we swap the left and mid and increse them
     * and if the mid is 1 then it is in correct position so move the mid and if mid is 2 then we swap the right and midle
     * and decrese the right , here we got a doubt that why dont we increase the mid here as we increse the mid during swapping
     * of the left and mid ???? The answer here is during swap of left and mid we need to increse both of them and due to if we have
     * [2,0,0,1] here left =2 and mid = 2 and mid will start from the beginnig only so already if found the 2 then we swap with right
     * so no need to reverify the mid we move on as the left will be come from the mid after verification only so in the high if we
     * swap the values the value will be sometimes 0 , 1 , 2  so, we need to reverify the value , inorder to that we didnt increse 
     * the mid value so we again check in another loop what is that value if 0 then swap with the left ,  but at left the mid
     * value is already verified , as mid starts from the 0 only ......
     */
    public static void sort012(int[] arr) {
        // code here
        //using binary search
        int low=0;
        int mid=0;
        int high=arr.length-1;
        //here we need to start the mid from the 0 due to sort from the beginning and check the mid <= high as we moving continuosly mid
        while(mid<=high){

            if(arr[mid]==0){
                swap(arr,low,mid);
                low++;
                mid++;
            }
            else if(arr[mid]==1){
              mid++;   
            }
            else{
                swap(arr,mid,high);
                high--;
            }
        }
        System.out.println(Arrays.toString(arr));
        
    }
    public static void swap(int[] a,int i,int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }
}