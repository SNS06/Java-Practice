import java.util.*;
public class StringTOInteger{
    
       /*  static int ToInteger(String s){
        int i=0;
        int n=s.length();
        int sign=0;
        int result=0;
        while(i<n&&s.charAt(i)==' '){
            //if there are any trailing spaces then ignore them and increase the pointer
            i++;
        }
        while(i<n&&(s.charAt(i)=='+'||s.charAt(i)=='-')){
            //check if there is any sign they have given and make that sign at the end of result
            sign=(s.charAt(i)=='-')?-1:1;
            i++;
        }
        while(i<n&&s.charAt(i)<='0'&&s.charAt(i)>='9'){
            //co;nvert the character in string to integer
            int digit=s.charAt(i)-'0';

            //check everytime that the result will exceeds the maximun and minimum value
            //here we have make subtraction to digit bcz if sometimes the result wil exceed and the result is integer it cannor
            //store the value on the basis of this we can check before by subtracting the value means near of that value then return it
            if(result>(Integer.MAX_VALUE-digit)/10){
                return (sign==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
            }

               //check that if the string contains any numeric values and convert into them to integer
               result=result*10+digit;
               i++;
        }
         
        if(sign==1){
            return result;
        }
        return -result;

    }*/
    public static int myAtoi(String s){
        int i=0;
        int sign=1;
        int n=s.length();
        int result=0;
        
        while(i<n&&s.charAt(i)==' '){
           i++;
        }
        if(i<n&&(s.charAt(i)=='-'||s.charAt(i)=='+')){
           sign=(s.charAt(i)=='-')?0:1;
           i++;
        }
       
   
        while(i<n&&s.charAt(i)>='0'&&s.charAt(i)<='9'){
           int digit=s.charAt(i)-'0';
               if(result>(Integer.MAX_VALUE-digit)/10){
                   return (sign==1)?Integer.MAX_VALUE:Integer.MIN_VALUE;
               }
               
               result=result*10+digit;
               i++;
        }
         if(sign==1){
           return result;
         }
         return -result;
           
       }
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter a string to convert into Integer:");
        String s=scanner.next();
        System.out.println(myAtoi(s));
            
    }
}
    

