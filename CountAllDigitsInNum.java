class CountAllDigitsInNum{
    public static void main(String[] args){
        System.out.println(result(342349));
        String s="hello";
        System.out.println(s.substring(1)+s.charAt(0));
    }
    static int result(int n){
          
          /*  int count=0;

        while(n>0){

            count++;
            n=n/10;
        }
        //here the time complexity will be O(log10(n)), cuz we have a hint like that the every time in loop we have been doing
        //the operation of n/10 means we can take time complexity as O(log10(n)) and if an iteration if we divide as n/5 then 
        //complexity will be O(log5(n)),etc.
        return count;
        */
        
        
        int res=(int)(Math.log10(n)+1);

        return res;
        
    }
}