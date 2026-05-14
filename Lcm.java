import java.util.*;
public class Lcm {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        int a=s.nextInt();
        int b=s.nextInt();
        System.out.println(a*b/gcd(a,b));
        //for finding the gcd in a better way
        System.out.println(GCD(20,15));
        
    }
    static int gcd(int a,int b){
        if(a==0){
            return b;
        }
        return gcd(b%a,a);
    }
     public static int GCD(int n1, int n2) {

        int a=n1;
        int b=n2;
       /*int GCD=1;
       int min=Math.min(n1,n2);
       
       for(int i=min;i>=0;i--){

        if(n1%i==0&&n2%i==0){
             return i;
        }
       }

       return GCD;
       */
       //Euclids Algorithm

       while(a>0&&b>0){

        if(a>b)
          //a-=b;
          a=a%b;
        
        else
           //b-=a;
           b=b%a;
        

       }

       int res=(a<=0)?b:a;

       return res;

     
    }
    
    
}
