import java.util.*;
class PostfixToInfix{
    public static void main(String[] args) {
        // goal :-> postfix to infix Infix: ((5+(3*2))-8)
        // A + B * C ^ D - E
        String str = "ABCD^*+E-";
        
        Stack<String>stack = new Stack<>();
        for(char ch:str.toCharArray()){
            
             if(Character.isLetterOrDigit(ch))
                stack.push(String.valueOf(ch));
             else{
                 String s1 = stack.pop();
                 String s2 = stack.pop();
                 
                 String res = '('+s2+ch+s1+')';
                 stack.push(res);
             }
        }
    
        System.out.println(stack.peek());
    }
}