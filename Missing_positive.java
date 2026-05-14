import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Missing_positive {
    // Function to find the smallest positive number missing from the array.
    public static int missingNumber(int[] arr) {
        // Your code here
        Arrays.sort(arr);
        int target=1;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] <= 0) continue;  // Skip negatives

            if (arr[i] == target) {
                target++;
            } else if (arr[i] > target) {
                return target;  // Found missing number
            }
        }
        return target;

    }
    public static void main (String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("Enter the size of array:");
        int n=Integer.parseInt(br.readLine());
        System.out.println("Enter the array:");
        String[] s=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(s[i]);
        }
        System.out.println(missingNumber(arr));
    }


}
