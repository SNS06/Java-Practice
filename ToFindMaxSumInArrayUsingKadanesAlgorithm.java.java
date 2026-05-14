import java.util.Arrays;
class ToFindMaxSumInArrayUsingKadanesAlgorithm{
    public static void main(String[] args){
         int[] array={4,6,-8,-4,2,1,2,3,4};
         int[] newArray=findMaxSum(array);
         System.out.println(Arrays.toString(newArray));
    }
    static int[] findMaxSum(int[] arr){
        //To find the max sum in an array we use the  kadanes algorithm
        //we initialize the 2 variables the maxsum and the cursum , The maxsum will store the maximum sum value in an array
        //the cursum will find the sum of vlaues in an array and if any time it becomes the negative value due to the element at the 
        //array then it will initialize to 0 and then again the cursum starts the finding of new sum starting at a new position
        //and if it maximum then the maximum value is printed
        //here we have been finding the cursum of finding max at starting due to the atleast we want to add one of the element to the
        //cursum and store it in max due to we have an array = [-9,-3,-4,-5,-7,-2] here we have found the cursum = -9 and if we use the 
        //max of the cursum and 0 at after summation of cursum and there will be always negative nos so we got the 0 always due to the 
        //reason of adding max after summation , so inorder to overocme that problem we need to max before the summation of cursum


        /*int maxsum=arr[0];//initially the maxsum value is the first element in an array
        int cursum=0;
        for(int num:arr){
            cursum=Math.max(cursum,0);
            cursum+=num;
            maxsum=Math.max(cursum,maxsum);
        }
        return maxsum;
        */


        //Sliding Window Using the Kadanes Algorithm,This algorithm is same as the  Kadanes but the window is slided
        //where we have been prevoiusly initialize the cursum=0 in kadanes then only the window is slided
        //And we gonna find here the indices of the max sum subArray in an array


        int maxsum=arr[0];
        int cursum=0;
        int maxR=0;
        int maxL=0;
        int Left=0;
        for(int Right=0;Right<arr.length;Right++){
            /*cursum+=arr[Right];
           if(cursum<0){
            cursum=0;
            Left=Right+1;
           }
            */
            
           if(cursum<0){
            cursum=0;
            Left=Right;
           }
           cursum+=arr[Right];

           if(cursum>maxsum){
            maxsum=cursum;
            maxL=Left;
            maxR=Right;
           }
        } 
        return new int[]{maxL,maxR};
    }

}