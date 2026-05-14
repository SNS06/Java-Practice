import java.io.BufferedReader;
import java.io.InputStreamReader;

public class Reverse_a_string {
    public static void main(String[] args) {
            BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
            try{
            String s=br.readLine();
            System.out.println(reverse(s)); 
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            
    }
    static String reverse(String str){
        String newString=new String();
        for(int i=str.length()-1;i>=0;i--){
            if(str.charAt(i)==' '){
                continue;
            }
            newString+=str.charAt(i);

        }
        return newString;
    }
}
