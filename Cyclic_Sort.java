import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;

public class Cyclic_Sort {
    public static void main(String[] args)throws IOException{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       
        System.out.println("Enter the size of array:");
        int n=Integer.parseInt(br.readLine());
        System.out.println("NOTE: Enter the array NUMBERS always start from ! only");
        System.out.println("NOTE: Enter the numbers in a range of Only 1 to "+n);
        
        System.out.println("Enter the array:");
        String[] s=br.readLine().split(" ");
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=Integer.parseInt(s[i]);
        }
        cyclicsort(arr);
        System.out.println(Arrays.toString(arr));


    }
    static void cyclicsort(int[] arr){
            int i=0;
            while(i<arr.length){
                int position=arr[i]-1;

                if(arr[i]>0&&arr[i]<=arr.length&&arr[i]!=arr[position]){
                    swap(arr,i,position);
                }

                else{
                    i++;
                }


            }
    }
    static void swap(int[] a,int i,int j){
        int temp=a[i];
        a[i]=a[j];
        a[j]=temp;
    }

}
