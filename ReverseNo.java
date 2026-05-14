import java.util.*;
class ReverseNo{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.println("enter a no to reverse:");
        int number=s.nextInt();
        int ans=0;
        int rem;
        while (number>0) {
             rem=number%10;
             number/=10;
             ans=ans*10+rem;
        }
        int b=10;
        int e=40;
        System.out.println("max of "+b+" and "+e+" is "+Math.max(b,e));
        System.out.println("reversed no is: "+ans);
    }
}