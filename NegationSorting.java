import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class NegationSorting{
    public static void main(String[] args) throws IOException{
        
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter size of array:");
       int n=Integer.parseInt(br.readLine());
       System.out.println("Note:Give an array of elements in the order of "+n);
       int[] arr=new int[n];
       String[] s=br.readLine().split(" ");
       for(int i=0;i<n;i++){
           arr[i]=Integer.parseInt(s[i]);
       }

       //Using negation rule

       for(int i=0;i<n;i++){

        if(arr[Math.abs(arr[i])]<0){
             System.out.println(Math.abs("First repeated element is: "+arr[i]));
             break;
       }

        else
           arr[Math.abs(arr[i])]=-arr[Math.abs(arr[i])];
           
       }



         
    }
    
}
