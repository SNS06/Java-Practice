import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.ArrayList;
import java.util.List;
class NotesAndCoins {
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        /*
        give input like thhis
             7
            Note 45
            Note 23
            Coin 12
            Note 12
            Coin 23
            Coin 90
            Note 78 */
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int t=Integer.parseInt(br.readLine());
        HashMap<String,List<String>>hmap=new HashMap<>();
        while(t-->0){
            String[] s=br.readLine().split(" ");
    /*we will use this method as if we insert elements in hash map with duplicate keys the values are replaced 
    for old values with new values after added and instead only one value will be last 
    ..so to overcome this the computeIfAbsent() method allows instead of replacing the values ,in only one 
    key we will store multiple values i.e.,{coins=[10,20,30],notes=[56,34,67]} like this */
  hmap.computeIfAbsent(s[0],k->new ArrayList()).add(s[1]);

        }
        List<String>coins=hmap.get("Coin");
        List<String>notes=hmap.get("Note");
        System.out.println("Coins :");
        for(String i:coins){
            System.out.println(i);
        }
        System.out.println("Notes :");
        for(String e:notes){
            System.out.println(e);
        }
        
        
    }
}

