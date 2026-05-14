import java.util.*;
class Palindrome {
    public static void main(String[] args){
        String s="100901";
        boolean bo;
        long start=System.nanoTime();
        bo=palOrNot(s);
        System.out.println(bo+" "+(System.nanoTime()-start));
        start=System.nanoTime();
        bo=palornot(s);
        System.out.println(bo+" "+(System.nanoTime()-start));
    }
    static boolean palOrNot(String p){
        //TWO-POINTER APPROACH
        int s=0;
        int e=p.length()-1;
        while(s<e){
            if(p.charAt(s)!=p.charAt(e)){
                    return false;
            }
            s++;
            e--;
            
        }
        return true;
        
        
    }

    static boolean palornot(String p){
        StringBuilder sb=new StringBuilder(p);
        return p.equals(sb.reverse().toString());
    }
   
    
}
