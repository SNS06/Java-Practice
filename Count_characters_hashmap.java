
import java.util.HashMap;
import java.util.Map;
public class Count_characters_hashmap {
    public static void main(String[] args){
        String st="SassyS";
        char cha='s';
        System.out.println(countChar(st,cha));
        //System.out.println('a'-'a');
       /*  Map<Character,Integer>m=countchar(st);
        for(Map.Entry<Character,Integer>mp:m.entrySet()){
            System.out.println("character "+mp.getKey()+" value "+mp.getValue());
        }
            */
    }
    /* 
    static Map<Character,Integer> countchar(String s){
        Map<Character,Integer>map=new HashMap<>();
        for(char ch:s.toCharArray()){
                map.put(ch,map.getOrDefault(ch,0)+1);
        }
        return map;

        
    }
    */
    static int countChar(String s,char c1){

        char[] ch=new char[26];

        for(char c:s.toCharArray()){
            if(Character.isUpperCase(c))
               c=Character.toLowerCase(c);
            ch[c-'a']++;
        }

        int ans=c1-'a';
        return ch[ans];

        
    }
    
    
}
