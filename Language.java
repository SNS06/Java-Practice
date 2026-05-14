import java.util.*;
public class Language {
    public static void main(String[] args){
        int num='a';
        System.out.println("implicit conversion from char to int:"+num);
        Scanner s=new Scanner(System.in);
        float n=s.nextInt();
        System.out.println("after taking int and converted to float:"+n);
        int g=257;
        byte b=(byte)g;
        System.out.println("byte value is:"+b);
        //for printing this type "chcp 65001" in any
        System.out.println("chinese characters are:");
        System.out.println("你好");
    }
    
}
