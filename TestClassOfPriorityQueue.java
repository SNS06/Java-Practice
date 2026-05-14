import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.Arrays;
import java.util.*;
class TestClassOfPriorityQueue{
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String[] s=br.readLine().split(" ");
        int n=Integer.parseInt(s[0]);
        int k=Integer.parseInt(s[1]);
        int[] array=new int[n];
         String[] str=br.readLine().split(" ");
        for(int i=0;i<n;i++){
            array[i]=Integer.parseInt(str[i]);
        }
         PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]); // Max-heap Comparator

        for (int i = 0; i < array.length; i++) {
            pq.offer(new int[]{array[i], i});
        }

        List<Integer> list = new ArrayList<>();
        while (k-- > 0 && !pq.isEmpty()) {
            list.add(pq.poll()[1] + 1);
        }

        //No need to sort list as we are polling from max heap
        for(int i:list){
            System.out.print(i+" ");
        }

    
      
    }
}

