class TwoMissingNos{
    public static void main(String[] args) {
        
        int[] arr={1,2,4,6,7};
        
        int xor=arr.length;
        xor=xor^arr.length+1;
        xor=xor^arr.length+2;
        
        for(int i=0;i<arr.length;i++){
            xor=xor^i;
            xor=xor^arr[i];
        }
        
        int dff=xor^~(xor-1);
        
        int a=0;
        int b=0;
        
        for(int i=0;i<arr.length;i++){
            
            if((dff&arr[i])!=0)
               a=a^arr[i];
              else
                b=b^arr[i];
        }
        
        for(int i=1;i<=arr.length+2;i++){
            if((dff&i)!=0)
              a=a^i;
              else
               b=b^i;
        }
        System.out.println(a+" "+b);

        
    }
}