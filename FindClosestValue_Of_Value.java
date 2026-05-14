import java.io.BufferedReader;
import java.io.InputStreamReader;

public class FindClosestValue_Of_Value{
    public static void main(String[] args){
        try{
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a Integer TO find the neared value of a no");//ex as 5.6 = 6

        String a=br.readLine();
        String[] s=a.split("\\.");
        String str=s[1];
        int number=Integer.parseInt(s[0]);
        int value=str.charAt(0)-'0';
        
        
        if(value<=5){
             System.out.println(number);
        }
        else if(value>=6){
            System.out.println(number+1);
        }
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }
    }
    
}
