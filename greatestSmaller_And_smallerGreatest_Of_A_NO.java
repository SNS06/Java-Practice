import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
class greatestSmaller_And_smallerGreatest_Of_A_NO {
    /*the input will be as
     * 5
       1
       4
       2
       3
       7
     */
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n=Integer.parseInt(br.readLine());
        int[] arr=new int[n];
        
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(br.readLine());
        }
       
       TreeSet<Integer> set = new TreeSet<>();

        for (int i = 0; i < n; i++) {
            Integer greatestSmaller = set.lower(arr[i]); // Efficiently find the greatest smaller
            Integer smallestGreater = set.higher(arr[i]); // Efficiently find the smallest greater

            System.out.println((greatestSmaller == null ? -1 : greatestSmaller) + " " + (smallestGreater == null ? -1 : smallestGreater));

            set.add(arr[i]); // Add the current element to the set for future lookups
        }
        //the below is an idea but not best approach due to more time complexity , but it works for the problem
        /*
       for (int i = 0; i < n; i++) {
            int greatestSmaller = -1;
            int smallestGreater = -1;

            for (int j = 0; j < i; j++) {
                if (arr[j] < arr[i]) {
                    greatestSmaller = Math.max(greatestSmaller, arr[j]); // Find the *greatest* smaller
                } else if (arr[j] > arr[i]) {
                    if (smallestGreater == -1 || arr[j] < smallestGreater) { // Find the *smallest* greater
                        smallestGreater = arr[j];
                    }
                }
            }
            System.out.println(greatestSmaller + " " + smallestGreater);
        }*/
        
        

    }
}
