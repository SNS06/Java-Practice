import java.util.Arrays;

class MissingRepeatingNumbers{
    public static void main(String[] args) {
        int[] arr={1,2,3,5,5,6,7,4};
        System.out.println(Arrays.toString(MissingRepeatNO(arr)));
    }
    public static int[] MissingRepeatNO(int[] a) {
        // Brute force approach - O(N) , S.C - O(N)
        // In this we use the hash arr and store the freq of valus and if found the freq as 0 then
        // it is the missed number and freq as 2 then it is the repeated numuber ..........
        /*
        int n = a.length; // size of the array
        int[] hash = new int[n + 1]; // hash array

        //update the hash array:
        for (int i = 0; i < n; i++) {
            hash[a[i]]++;
        }

        //Find the repeating and missing number:
        int repeating = -1, missing = -1;
        for (int i = 1; i <= n; i++) {
            if (hash[i] == 2) repeating = i;
            else if (hash[i] == 0) missing = i;

            if (repeating != -1 && missing != -1)
                break;
        }
        int[] ans = {repeating, missing};
        return ans;
        */

        // Optimal approach - O(N) ,S.C - O(1) - Sumaation Based approach
        // Here we will find the sum of arr and using the formula and using the arr
        // In before missing number we got the diff as the missing number in a correct way
        // and if we do for this we got the wrong results cuz there should be on is missed and other
        // is missing so we don't got the direct missing we got the both missed and repeated as combination
        // so we find that combination as we  have
        // [3,5,4,1,1] fsum = 15 and sum = 14 and assume that x = repeatedno and y = missedno diff=fsum-sum 
        // if we find the diff = 15-14 = 1 which is the not (x) repeated value but the diffece b/w 
        // the repeated and missied value but we dont know it is x-y (or) y-x  ----  so take another
        // [1,2,3,6,7,5,7] fsum = 28 and sum = 31 and diff = -3 which is diff b/w x and y so 
        // from the above 1st we got as equaltion diff = 1 which is y-x and for the diff = -3 which is
        // y-x as in the answer i have seen ie., 2-1 = 1 & 4-7 = -3 ---> and means we got as the formula 
        // y-x = fsum - sum ---->  sum - fsum = x - y so we got the formula but we dont got directly
        // the both x and y we got only the equaltion but one eq is not enough for 2 values we need 2eqs
        // for taht also find the squares of sum of arr and we got eq as the 
        // [3,5,4,1,1] and fsqrs = 55 and sqrs = 52 and diff = 55 - 52 = 3 and which is diff b/w the 
        // x,y=[1,2] ,  y^2-x^2 = 4-1 =3 and we got formula as the y^2-x^2 = fsqrs - sqrs and
        // we got sqrs - fsqrs  = x^2-y^2 and we find the both eqs like that ................  

        long n = a.length; // size of the array
        // Find Sn and S2n:
        long SN = (n * (n + 1)) / 2;
        long S2N = (n * (n + 1) * (2 * n + 1)) / 6;

        // Calculate S and S2:
        long S = 0, S2 = 0;
        for (int i = 0; i < n; i++) {
            S += a[i];
            S2 += (long)a[i] * (long)a[i];
        }

        //S-Sn = X-Y:
        
       // Actual sum (from array): S = correct sum − 𝑌 + 𝑋 ,  S = correct sum − Y + X
        long val1 = S - SN;

        // S2-S2n = X^2-Y^2:
        long val2 = S2 - S2N;

        //Find X+Y = (X^2-Y^2)/(X-Y):
        val2 = val2 / val1;

        //Find X and Y: X = ((X+Y)+(X-Y))/2 and Y = X-(X-Y),
        // Here, X-Y = val1 and X+Y = val2:
        long x = (val1 + val2) / 2;
        long y = x - val1;

        int[] ans = {(int)x, (int)y};
        return ans;



        // Optimal approach -O(N) , S.C -O(1) - XOR operation
        // In this we find the repeated and missed number in an array but we before do as the 
        // for missing numbr just xor and we found it but here if we do xor we got xor of both
        // combination of x and y so we need to find the differentiating bit i.e., right-most
        // bit and divdie the array in two types based on the differentiating bit and then find those
        // xors we got our answer ...........
        // as we have array = [3,5,4,1,1] and we find the xor of the indexes and the values in it 
        // xor = 1^2^3^4^5 ^ 1^1^3^4^5 = 2 ^ 1 = 3 which we got a combination of repeated and the missed
        // number but this is being xored so we need to find those so for that we find the differentiating
        // bit - Means the 1st right-most bit which is differd b/w the 2 and 1 and as
        //                                  2 = 0 0 1 0
        //                                  1 = 0 0 0 1
        //                           result-3 = 0 0 1 1  so observe here the 1st rightmost bit is 
        // 1 which if differs so it finds as xor^ ~(xor-1) = 0 0 1 1 ^ ~(0 0 1 0) = 0 0 1 1  ^ (1 1 0 1)
        // = 0 0 0 1 =(1) so the rightmost differntiated bit is the 1 which is seen the xor of 1 & 2
        // so we got this bit we need to divdie the arr based on bit whcih multiplies givs 0 and 1 
        // so we got as                     multiplies      0 0 0 1          not multiplies
        //                                1 1 1 3 3 5 5       |                    2 4 4
        // ao hwew in multiplies qw got 1 which is repeated and 2 in other which is missed so 
        // we  need to find this how means we have divided the array and after this we find the 
        // xor of numbers and idxs as above we got multiplies as 1 and not as 2 but here also 
        // we dont know whcih is repeated and missed so for that we again travesse the array and 
        // take one value as 2 (or) 1 take 2 and count in arr we got freq = =1 whcih is the missed 
        // if we got as 2 ehch is repeated ...............

        /*
         int n = a.length; // size of the array
        int xr = 0;

        //Step 1: Find XOR of all elements:
        for (int i = 0; i < n; i++) {
            xr = xr ^ a[i];
            xr = xr ^ (i + 1);
        }

        //Step 2: Find the differentiating bit number:
        int number = (xr & ~(xr - 1));

        //Step 3: Group the numbers:
        int zero = 0;
        int one = 0;
        for (int i = 0; i < n; i++) {
            //part of 1 group:
            if ((a[i] & number) != 0) {
                one = one ^ a[i];
            }
            //part of 0 group:
            else {
                zero = zero ^ a[i];
            }
        }

        for (int i = 1; i <= n; i++) {
            //part of 1 group:
            if ((i & number) != 0) {
                one = one ^ i;
            }
            //part of 0 group:
            else {
                zero = zero ^ i;
            }
        }

        // Last step: Identify the numbers:
        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] == zero) cnt++;
        }

        if (cnt == 2) return new int[] {zero, one};
        return new int[] {one, zero};
        */
    }
}