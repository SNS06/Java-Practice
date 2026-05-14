import java.util.*;
public class Patterns {
    public static void main(String[] args){
        Scanner s=new Scanner(System.in);
        System.out.println("enter a no :");
        int n=s.nextInt();
        pattern(n);
    }
    static void pattern(int n){
        int o=n;
        n=2*n;
        for(int row=0;row<=n;row++){
            for(int col=0;col<=n;col++){
                int index=o-Math.min(Math.min(row,col),Math.min(n-row,n-col));
                System.out.print(index+" ");
                 }
                 System.out.println();
        }
    }
    
}
