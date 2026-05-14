import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.*;
class Switch_case_lamda{
    public static void main(String[] args)throws IOException {
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        System.out.println("enter a dayname to know the day:");
        String s=br.readLine().trim();
        switch(s){
            case "Monday"-> System.out.println("day 1");
            case "Tuesday"-> System.out.println("day 2");
            case "Wednesday"-> System.out.println("day 3");
            case "Thursday"-> System.out.println("day 4");
            case "Friday"-> System.out.println("day 5");
            case "saturday"-> System.out.println("day 6");
            case "Sunday"-> {
                System.out.println("day 7");
                System.out.println("a holiday enjoy it!");
        }
        default-> System.out.println("enter correct day name");

    }
}
}