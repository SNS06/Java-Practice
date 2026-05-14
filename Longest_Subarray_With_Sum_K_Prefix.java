import java.util.HashMap;

class Longest_Subarray_With_Sum_K_Prefix_Sum{
   public static void main(String[] args){
      
      int[] arr={2,0,0,0,0,0,0,1,-1};
      int target=3;
     //find the contigous subarray of target 
      System.out.println(longestSubarray(arr,target));
   }
    public static int longestSubarray(int[] nums, int k) {
        int n=nums.length;
        
        /*In this approach we gonna use the PrefixSum Approach , cuz we need to find the max length of indexes in array of tht
         * target i.e., there are many posilble sums we got but we need to find the max length of the target sum
         *                                                0 1 2 3 4 5
         * How it Works??? ------- we hava an array a = [10,5,2,7,1,9] target = 15 here we need to find the sum at each iteration
         * sum = 10 check if the sum is equal to the target 10 = = 15 (X) so add the 10 sum in hash map..Here we use the hash map
         * for storing the keys as the sum and the sum at particular indexes as the values and we check if sum exists in arry if not
         * then add the sum cause we got an array as [2,0,0,0,0,1] here if we make the hashmap chat every time 0 as map = [2:0,2:1,2:2,2:3,2:4,3:5]
         *  here it will take maxLen = 5 - 4 = 1 but all are 0's so inorder to overcom we dont change if suplicate value arises.
         *  the maxSubarray = 6 so we need to make only the first occurence 
         * in the hashmap and after sum = 15 here equals so maxLen = 2 (i+1) (as it is 0-basedIndex) and again see other possible answers
         * and hash map adds as [10 : 0 , 15 : 1 ,17 : 2] sum = 17 and it wil check the rem varibale (it is used to check whether any 
         * posssible subarrays ) like if we have above [5,2,7,1] is a subarray that is we need to delete the first index so it is useful l
         * like this rem = sum - k(target) , rem = 17 - 15 = 2 and checks if 2 will be thre in map as sum (x) so moves sum = 25
         * it fails and add to map [10 : 0, 15 : 1, 17 : 2, 24 : 3 , 25 : 4 ] so the sum = 25 and rem = 25 - 15 = 10 and the 
         * 10 is in map so we remove that index and we got a subarray of the target why we do this means we have been finding the
         * sum in a linear fashion and somewhere we dont know that we got a target subarray as we dont need to ignore anything
         * we knor that rem = sum - target as the target will come on differnce of the sum that we have got till and the sum
         * that we need to make as rem aso target = sum - rem  , so here we have got 15 as sum on removal of 10(0th idx)
         * so maxLen = max (maxLen , i - map idx of that sum) and like this move on .......  
        */


        int sum=0;//this will add the values in array from 0 to n-1
        int maxLen=0;//max length at each iteration

        HashMap<Integer,Integer>map=new HashMap<>();

        for(int i=0;i<n;i++){

            sum+=nums[i];//sum all the possible numbers

            if(sum==k)//chrcking the sum is equal to the k
               maxLen=Math.max(maxLen,i+1);//as it starts from the 0
            
            int rem = sum - k;//here we can say that k = sum - (some value) i.e., we got k value if the sum of the till index
            //is subtracted with the any number in the array and that some value is flinded on the basis of the above formula
            //and then we check whether that value is in map or not if then we can easily remove it and find the maxlen
            if(map.containsKey(rem)){

                int diff=i-map.get(rem);//diff of current index to the sum index 

                maxLen=Math.max(maxLen,diff);
            }

            if(!map.containsKey(sum))//not contains then add
               map.put(sum,i);

        }

        return maxLen;
      
    }
}