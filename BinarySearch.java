
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Arrays;

public class BinarySearch{
    public static void main(String[] args){
        try{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a array of elements:");
        String[] s=br.readLine().split(" ");
        System.out.println("Enter a target value to search:");
        int target=Integer.parseInt(br.readLine());
        int[] array=new int[s.length];
        for(int i=0;i<s.length;i++){
               array[i]=Integer.parseInt(s[i]);
        }
        //by using the built in method using bs in arrays 
        int aaa=Arrays.binarySearch(array, target);
        System.out.println("using bb as:"+aaa);
        int[] ar=binarySearchRange(array,target);
        System.out.println(Arrays.toString(ar));
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
    }
    /* 
    static int[] binarysearch(int[] nums,int target){
        int start=0;
        int end=nums.length-1;
        
        while(start<=end){
           int mid=(start+(end-start))/2;
           if(nums[mid]==target){
              
              while(start<=end){
               if((mid-1)!=-1&&nums[mid-1]==target){
                   start=mid-1;
               }
               if((mid+1)!=nums.length&&nums[mid+1]==target){
                end=mid+1;

               }
               if(nums[mid-1]!=target&&nums[mid+1]!=target){
                break;
               }

              }
           }
           else if(target<nums[mid]){
            end=mid-1;
           }
           else{
            start=mid+1;
           }
        }
        return new int[]{start,end};
    
    }*/
    static int[] binarySearchRange(int[] nums, int target) {
        int first = findFirst(nums, target);
        int last = findLast(nums, target);
        return new int[]{first, last};
    }
    
    static int findFirst(int[] nums, int target) {
        int index = -1;
        int start = 0;
        int end = nums.length - 1;
    
        while (start <= end) {
            int mid = start + (end - start) / 2; // Prevent integer overflow
            if (nums[mid] >= target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
            if (nums[mid] == target) {
                index = mid;
            }
        }
        return index;
    }
    
    static int findLast(int[] nums, int target) {
        int index = -1;
        int start = 0;
        int end = nums.length - 1;
    
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] <= target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
            if (nums[mid] == target) {
                index = mid;
            }
        }
        return index;
    }
}