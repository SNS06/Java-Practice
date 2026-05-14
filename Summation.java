
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
class Summation {
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(br.readLine());
        for(int c=0;c<t;c++){
            
            long n = Long.parseLong(br.readLine());
            
            long ans = 0;
            long root = (long)Math.sqrt(n);
            for(long i=1;i<=root;i+=1){
                ans = ans+=(n/i);
            }
            ans = ans*2-(root*root);   
            System.out.println(ans);   
          
        }
    }
    
}


