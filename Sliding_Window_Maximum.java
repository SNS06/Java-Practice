import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class Sliding_Window_Maximum{
    public static List<Integer> slidingWindowMaximum(List<Integer> nums, int k) {
       
        //most optimized sliding window deque method
        ArrayDeque<Integer> q = new ArrayDeque<>(k); // stores *indices*
        ArrayList<Integer> res = new ArrayList<>();
        if(k>nums.size()){
            System.out.println("NOt possible give the size of k less than size of list");
            return res;
        }
        for (int i = 0; i < nums.size(); i++) {
            while (!q.isEmpty() && nums.get(q.getLast()) <= nums.get(i)) {
                q.removeLast();
            }
            q.addLast(i);
            // remove first element if it's outside the window
            if (q.getFirst() == i - k) {
                q.removeFirst();
            }
            // if window has k elements add to results (first k-1 windows have < k elements because we start from empty window and add 1 element each iteration)
            if (i >= k - 1) {
                res.add(nums.get(q.getFirst()));
            }
        }
        return res;
        
        //my solution using sliding window is using two pointer approach
          /*   List<Integer>list=new ArrayList<>();
        int left=0;
        int right=1;
        int max=nums.get(0);
      
        while(right<nums.size()){
            if(right-left+1<=k){
                max=Math.max(nums.get(right),max);
                right++;
            }
            else{
                list.add(max);
                left=left+1;
                right=left+1;
                max=nums.get(left);
            }
           
        }
        list.add(max);
        
            
        return list;
        */
         
         
    }

    public static List<String> splitWords(String s) {
        return s.isEmpty() ? List.of() : Arrays.asList(s.split(" "));
    }

    public static void main(String[] args) {
        //input as
        //1 4 9 2 4 2 5
         //3
        Scanner scanner = new Scanner(System.in);
        List<Integer> nums = splitWords(scanner.nextLine()).stream().map(Integer::parseInt).collect(Collectors.toList());
        int k = Integer.parseInt(scanner.nextLine());
        scanner.close();
        List<Integer> res = slidingWindowMaximum(nums, k);
        System.out.println(res.stream().map(String::valueOf).collect(Collectors.joining(" ")));
    }
}
