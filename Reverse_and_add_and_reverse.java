import java.util.ArrayList;
 import java.util.List;
import java.util.Scanner;
class Reverse_and_add_and_reverse{
    
    public static void addTwoNumbers(int[] l1, int[] l2) {
         int n1=convert(l1);
         System.out.println("after converting an n1 array to integer:"+n1);
         int n2=convert(l2);
         System.out.println("after converting an n2 array to integer:"+n2);
         int r1=reverse(n1);
         System.out.println("after reversing an r1 integer:"+r1);
         int r2=reverse(n2);
         System.out.println("after reversing an r2 integer:"+r2);
         int c=r1+r2;
         System.out.println("after adding "+r1+"and"+r2+" integer:"+c);
         int number=reverse(c);
         System.out.println("after reversing an "+c+" integer:"+number);
        List<Integer> array = numberToArray(number);
        System.out.println("after converting an number to integer array :");
        System.out.println(array); 

        
    }
    static int convert(int[] a){
        StringBuilder s=new StringBuilder();
        for(int n:a){
            s.append(n);
        }
        return Integer.parseInt(s.toString());
    }
    static int reverse(int a){
        int l=0;
        while(a>0){
            int k=a%10;
            a/=10;
            l=l*10+k;
        }
        return l;

    }
    public static List<Integer> numberToArray(int num) {
        List<Integer> result = new ArrayList<>();
        while (num > 0) {
            int digit = num % 10; // Extract the last digit
            result.add(0, digit); // Add the digit to the beginning of the list
            num /= 10; // Remove the last digit from the number
        }
        return result;
    }
    public static void main(String[] args) {
        int[] a1={2,4,3};
        int[] a2={5,6,4};
        
        addTwoNumbers(a1,a2);
    }
}
