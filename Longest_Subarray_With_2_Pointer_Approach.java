public class Longest_Subarray_With_2_Pointer_Approach{
    public static void main(String[] args){
        int[] arr={2,0,0,0,1,2,1,1,0,0,0,0,1,0,1,1};
        int target=3;
        //This 2 pointer approach works for the only positives and prefix sum works for the both positives and negatives
        System.out.println(longestSubarray(arr,target));
    }

    static int longestSubarray(int[] nums,int k){
         int n=nums.length;
        //Using 2-pointer approach

        /* In this we use the 2 pointers of one is for adding the numbers and another is for the moving based on the less than or greater than
         *                            l r - -                          target=3
         * here we have an array a = [0,0,1,2,1,1,1,0,0,0,0,3] an array we will move the 2 pointers sum = 0 (add only the values of the right pointer)
         *                                                                                                                             l       r
         * and here sum < k so move right and add sum = 1 , sum = 3 so maxLen = r - l + 1 = 3 - 0 + 1 = 4 so we move if there are any [0,0,1,2,1,1,1,0,0,0,0,3]
         * sum = 4 > k(3) so we also check that here the sum is greate and check that if any subarrays between the l and r the sum is k so check till sum > k
         * i.e., subtract the sum that we will have with the left pointer i.e., sum = sum - 0 = 4-0=4 - 1 =3 so we got an array of [2,1] but the length is small so,
         * move forward (here we will check the sum==k only after the condition sum>k s, cuz sometimes it will be equal after the moving left pointer forward) 
         *            l   r
         * arr = [0,0,1,2,1,1,1,0,0,0,0,3] sum=4 > 3 so we got another subarray = [2,1] and again check we got subarr=[1,1,1] and after moving forward we got as
         * [0,0,0,0,3] of maxlen = 5   
         */

         int left=0,right=0;
         int maxLen=0;
         int sum=nums[0];

         while(right<n){

            while(sum > k && left <= right){
                
                sum-=nums[left];//if sum greater then remove the each left elements

                left++;
            }

            if(sum==k){
                maxLen=Math.max(maxLen,right-left+1);
            }

            right++;
            //check after increment if it exceeds
           if(right<n){
                  
                sum+=nums[right];
           }
         }

         return maxLen;
    }
    
}
