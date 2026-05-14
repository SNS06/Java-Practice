 import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;
class SpecialNo{
    public static void main(String args[] ) throws Exception {
        //BufferedReader
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
       int N=Integer.parseInt(br.readLine());

        List<Integer> specialNumbers = generateSpecialNumbers(N);
 
        // Count coprime pairs
        int coprimePairsCount = countCoprimePairs(specialNumbers);
 
        // Print the result
        System.out.println(coprimePairsCount);
 
        
    }
 
    // Generate all special numbers <= N
    private static List<Integer> generateSpecialNumbers(int N) {
        List<Integer> specialNumbers = new ArrayList<>();
        generateSpecialNumbersRecursive("", N, specialNumbers);
        return specialNumbers;
    }
 
    private static void generateSpecialNumbersRecursive(String current, int N, List<Integer> specialNumbers) {
        if (!current.isEmpty()) {
            try {
                int number = Integer.parseInt(current);
                if (number <= N) {
                    specialNumbers.add(number);
                } else {
                    return;
                }
            } catch (NumberFormatException e) {
                // Handle very large numbers gracefully
                return;
            }
        }
 
        // Generate next special numbers by appending '4' or '7'
        if (current.length() < 10) { // Limit the length to avoid extremely large numbers
            generateSpecialNumbersRecursive(current + '4', N, specialNumbers);
            generateSpecialNumbersRecursive(current + '7', N, specialNumbers);
        }
    }
 
    // Count coprime pairs among the list of special numbers
    private static int countCoprimePairs(List<Integer> specialNumbers) {
        int count = 0;
        int size = specialNumbers.size();
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j < size; j++) {
                if (gcd(specialNumbers.get(i), specialNumbers.get(j)) == 1) {
                    count++;
                }
            }
        }
        return count;
    }
 
    // Calculate GCD of two numbers
    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
}
    

