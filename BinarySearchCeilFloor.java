import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		  int[] arr={3,4,4,7,8,10};
        int x=4;
        
        int low=0;
        int high=arr.length-1;
        int ceil=0;
        int floor=0;
        while(low<=high){
            int mid=(low+high)/2;
            
            if(arr[mid]<=x){
                floor=arr[mid];
                low=mid+1;
            }
            else{
                ceil=arr[mid];
                high=mid-1;
            }
        }
        
        System.out.println(ceil+" "+floor);
        
        

	}
}
