
import java.util.*;
class EliminationGame{
   public static void main(String[] args) {
     System.out.println(lastRemaining(1)+" "+9/2);
   }
        public static int lastRemaining(int n) {
            int head = 1;
            int step = 1;
            int remaining = n;
            boolean left = true;
    
            while (remaining > 1) {
                if (left || remaining % 2 == 1) {
                    head = head + step;
                }
                remaining = remaining / 2;
                step = step * 2;
                left = !left;
            }
            return head;
        }
    }