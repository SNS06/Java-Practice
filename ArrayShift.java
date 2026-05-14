import java.io.*;


public class ArrayShift {

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int t = Integer.parseInt(br.readLine()); // Read number of test cases

        for (int test = 0; test < t; test++) {
            String[] firstLine = br.readLine().split(" ");
            long n = Long.parseLong(firstLine[0]); // Read array size
            long k = Long.parseLong(firstLine[1]); // Read number of elements to shift

            String[] secondLine = br.readLine().split(" ");
            long[] a = new long[(int) n]; // Declare array with correct size (cast n to int)

            for (int i = 0; i < n; i++) {
                a[i] = Long.parseLong(secondLine[i]); // Read array elements as long
            }

            // Efficiently shift elements using a single loop and modulo operation
            long temp = a[(int) ((n - k) % n)]; // Store element to be shifted first
            for (int i = (int) ((n - k) % n); i < n - 1; i++) {
                a[i + 1] = a[i];
            }
            a[0] = temp;

            // Print the shifted array
            for (long element : a) {
                System.out.print(element + " ");
            }
            System.out.println(); // Add newline for each test case
        }

        br.close(); // Close BufferedReader
    }
}

