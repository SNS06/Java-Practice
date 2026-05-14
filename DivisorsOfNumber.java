import java.util.*;
class DivisorsOfNumber{
    public static void main(String[] a){
   System.out.println(Arrays.toString(func(6)));
    }
     public static int[] func(int n){
     int[] arr=new int[n];
         int k=0;
        //BruteForceApproach
        /*  
         
          
          for(int i=1;i<=n;i++){
               if(n%i==0)
                 arr[k++]=i;
          }

          return Arrays.copyOf(arr,k);
          */
           //refers to 1 X 36
           //          2 X 18
           //          3 X 12
           //          4 X 9
           //          6 X 6  
           //--------------------------   eliminating below with finding the sqrt as they are repeated
           //          9 X 4
           //          12 X 3
           //          18 X 2
           //          36 X 1
          //Optimal approach
          //that is if all the no's are divisible by the numuber for the
          //non-negative integer then the half of the array will
          //be repeating
          int sqt=(int)Math.sqrt(n);

          for(int i=1;i<=sqt;++i){

              if(n%i==0){
                 arr[k++]=i;
                  //here we have written this condition , cuz if the same nunmber divisible such as 6X6 then we need to add only one
                 if(i!=(n/i)){
                    arr[k++]=n/i;
                 }
              }
                
          }

          return Arrays.copyOf(arr, k);
        }
}