import java.util.*;
class Prime_Or_Not{
    public static void main(String[] args){
        System.out.println(prime(4));
    }

    static boolean prime(int num){
        if(num<=1){
                return false;
        }

        if(num==2){
            return true;
        }

        if(num%2==0){
            return false;
        }

        for(int i=3;i<=Math.sqrt(num);i+=2){

            if(num%i==0){
                return false;
            }
        }

        return true;
    }
}
