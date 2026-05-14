import java.util.*;
public class Count_char_StreamAPI {
   
    public static void main(String[] args){
   
        Scanner s=new Scanner(System.in);

        System.out.println("Enter a string: ");
        
        String st=s.nextLine();

        System.out.println("Enter a character to count: ");

        char c=s.next().charAt(0);
        
        System.out.println(countOccurences(st,c));
    }

    static int countOccurences(String str,char c){

        return (int)str.chars().filter(ch->ch==c).count();
    }


    
}
