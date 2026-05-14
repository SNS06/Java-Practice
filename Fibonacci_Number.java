class Fibonacci_Number{
    static int[] memo=new int[100];
    static{
          memo[0]=0;
          memo[1]=1;

          for(int i=2;i<100;i++){

            memo[i]=memo[i-1]+memo[i-2];
          }

    }
    public static void main(String[] args){
    
      System.out.println(fib(2));
    }
    public static int fib(int n) {
        //your code goes here
        return memo[n];
        //return fibonacci(n);
    }

   /* public int fibonacci(int n){
            if(n==0)
               return 0;
            if(n==1)
               return 1;

            return fibonacci(n-1)+fibonacci(n-2);

    }
    */
}