public class Sliding_Window{
    public static void main(String[] args){
        int[] array={1,-1,3,5,2};
        System.out.println(windowslide(array,8));
    }
    static int windowslide(int[] arr,int k){
        //sliding window pattern of an Brute Force approach
        //given array [1,-1,3,4,5] find the max consecutuve index of k<=7
        /*int maxsum=0;
        for(int i=0;i<arr.length;i++){
            int sum=0;
            for(int j=i;j<arr.length;j++){
                sum+=arr[j];
                  if(sum<=k){
                    maxsum=Math.max(maxsum,j-i+1);
                  }
                  else if(sum>k){
                        
                            break;
                  }
            }
        }
        return maxsum;
        */
        //so the better sliding window of o(n) time complexity is use left and right pointers
        int maxsum=0;
        int l=0,r=l+1;
        int sum=0;
        while(r<arr.length){
             sum+=arr[r];
             while(sum>k){
                sum-=arr[l];
                l++;
                
             }
             if(sum<=k){
                maxsum=Math.max(maxsum,r-l+1);
             }
             r++;
        }
        return maxsum;
    }
    
}
