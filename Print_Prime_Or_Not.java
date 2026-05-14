class Print_Prime_Or_Not{
    public static void main(String[] args) {
        int[] arr = {-23,0,1,2,3,4,5,7,9,11,12,13,15,17};
        
        for(int i:arr)
            System.out.println(func(i)?i+" prime":i+" is not prime");
        

    }
    
    public static boolean func(int num){
        
        if(num<=1)
          return false;
        if(num==2||num==3)
            return true;
        if(num%2==0||num%3==0)
          return false;
        for(int i=5;i*i<=num;i++){
            
            if(num%i==0||num%(i+2)==0)
              return false;
        }
        
        return true;
        
    }
}