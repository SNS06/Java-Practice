import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Reverse_Str_Recursion{

    public static void main(String[] args) throws IOException{

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String str = br.readLine();

        recursion(0,str);
    }

    public static void recursion(int idx,String str){

        if(str==null||idx==str.length())
          return;
        recursion(idx+1,str);
        System.out.print(str.charAt(idx));
    }
    
}
