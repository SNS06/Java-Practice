import java.util.*;
class CountNoRepeat{
    public static void main(String[] args) {
        
     int n,res;
     Scanner s=new Scanner(System.in);
     System.out.println("enter a no:");
     n=s.nextInt();
     System.out.println("enter a no to calculate repeats:");
     int r=s.nextInt();
     int count=0;
     while(n>0){
           res=n%10;
           if(res==r){
            count++;
           }
           n=n/10;
     }
     System.out.println(r+" repeats "+count+" times ");
}
}