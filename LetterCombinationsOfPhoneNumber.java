import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.*;
public class LetterCombinationsOfPhoneNumber {
    public static void main(String[] args) throws IOException {
        // Tree Recursion - O(4^N) , S.C - O(4^N)
        // In this we take the first character of digits and take all the characters of
        // all the next digits and find the combos and add to the list and take the next char
        // of the first digit and again ...... Do this till the all the comcos of the first
        // number in the digits are completed ...........
        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String arr = br.readLine();
        
        List<String>list = new ArrayList<>();
        String[] com = {"abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
       Combos(0,new StringBuilder(),arr,com,list);

       for(String i:list){
        System.out.print(i+" ");
       }


    }

    public static void Combos(int idx,StringBuilder res,String str,String[] com,List<String>list){

        if(idx==str.length()){
            list.add(res.toString());
            return;
        }
        String letters = com[str.charAt(idx)-'2'];

        for(char letter : letters.toCharArray()){

            res.append(letter);
            Combos(idx+1,res,str,com,list);
            res.deleteCharAt(res.length()-1);
        }
    }
}