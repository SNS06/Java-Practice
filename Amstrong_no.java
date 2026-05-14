
import java.util.*;
import java.io.IOException;
class Amstrong_no{
    public static void main(String[] args)throws IOException {
       // BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
       Scanner br=new Scanner(System.in);

       System.out.println("enter a no:");
        int a=br.nextInt();
        int num=a;
        int sum=0;
        while (a>0) {
            int rem=a%10;
             sum=sum+rem*rem*rem;
             a=a/10;
        }
        if(sum==num){
        System.out.println("amstrong no");
        }
        else{
           System.out.println("not an amstrong");
        }
        String s="Hello Babe Here i  am  ";
        System.out.println(s.trim());
        String str="HELLo";
        System.out.println(str.substring(0, 2));
        System.out.println(1^2);

    }
}