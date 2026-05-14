import java.util.*;
import java.lang.*;
import java.io.*;

class Fibonacci_Various_DP
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		
// 		Scanner sc = new Scanner(System.in);
		
// 		fibonacci - Using memoization
        
        // int[] fib = new int[6];
        // Arrays.fill(fib,-1);
        // fib[0] = 0;
        // fib[1] =1;
        // // Tabulation
        // for(int i=2;i<=5;i++){
        //     fib[i] = fib[i-2]+fib[i-1];
        // }
        
        // System.out.println(fib[5]);
        
        // also as :->
        int prev1 = 0,prev2 = 1;
        for(int i=2;i<=6;i++){
            int curr = prev1+prev2;
            prev1 = prev2;
            prev2 = curr;
        }
        
        System.out.println(prev2);
        
        // System.out.println(func(5,fib));
        // System.out.println(fib[3]);
	}
	
// 	public static int func(int n,int[] fib){
// 	    if(n<=1)
// 	      return n;
// 	    if(fib[n]!=-1)
// 	      return fib[n];
	      
// 	    return fib[n] = func(n-1,fib)+func(n-2,fib);
// 	}
}