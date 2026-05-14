import java.util.Scanner;
class Odd_NO_Or_Not{
    public static void main(String[] args){
           Scanner s=new Scanner(System.in);
           System.out.println("Enter a no to verofy it is odd or not: ");
           int number=s.nextInt();
           System.out.println("The "+number+" is ODD:"+Odd_NOT(number));
    }
    static boolean Odd_NOT(int num){
        return (num&1)==1;//for odd
        //for even check like (n&1)==0 or not
    }
}