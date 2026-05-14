import java.util.*;
class kthSmallest{
    public static int kSmallest(int[] arr, int k) {
        // Your code here
        //Arrays.sort(arr);
        //return arr[k-1];
         PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> b - a); // Max-Heap using custom comparator

        
        for(int i=0;i<k;i++){
            pq.add(arr[i]);
        }
        for(int i=k;i<arr.length;i++){
            if(pq.peek()>arr[i]){
                pq.poll();
                 pq.add(arr[i]);
            }
            
        }
        return pq.peek();
        
    }
    public static void main(String[] args){
        int[] nums={245,78,1,2,90,34};
        int val=kSmallest(nums, 4);
        System.out.println(val);
    }
}
