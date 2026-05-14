import java.util.*;
class ZigZagConversion{
    public static void main(String[] args){
        //the zigzag conversion for "PAYPALISHIRING" is no.ofrows=3
        /*P   A   H   N
          A P L S I I G
          Y   I   R
          */
        //and for "PAYPALISHIRING", numRows = 4
        /*
          P     I    N
          A   L S  I G
          Y A   H R
          P     I
         */
        /*
         * means at conclusion the format should be as
         |     |     |
         |   | |   | | 
         | |   | |   | 
         |     |     |......etc
         i.e.,reverse of 'N'
         */
        String result=convert("Hello",2);
        System.out.println(result);
    }
    public static String convert(String s, int numRows) {
       /*
       //it increses the timecomplexity
        int r=0;
        int c=0;
         if (numRows == 1 || s.length() <= numRows) {
        return s;
    }
    int colen=s.length();
    boolean goingDown=true;
        char[][] matrix=new char[numRows][colen];
    for (int i = 0; i < s.length(); i++) {
    matrix[r][c] = s.charAt(i);
    if (numRows > 1) {
        if (r == 0) {
            goingDown = true;
        } else if (r == numRows - 1) {
            goingDown = false;
        }

        if (goingDown) {
            r++;
        } else {
            r--;
            c++;
        }
    } else {
        c++;
    }
}
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<matrix.length;i++){
             for(int j=0;j<matrix[i].length;j++){
                if (matrix[i][j] != '\u0000') { // Check for default char (null) if not initialized with spaces
            sb.append(matrix[i][j]);
        }
             }
        }
        return sb.toString();
    
    */
    if(numRows==0||numRows==1||numRows>=s.length()){
        return s;
    }
    int idx=0,d=1;
    List<Character>[] matrix=new ArrayList[numRows];
    for(int i=0;i<numRows;i++){
        matrix[i]=new ArrayList<>();
    }
    for(char ch:s.toCharArray()){
        matrix[idx].add(ch);
        if(idx==0){
            d=1;
        }
        else if(idx==numRows-1){
            d=-1;
        }
        idx+=d;
    }
    StringBuilder sb=new StringBuilder();
    for(List<Character>elem:matrix){
        for(char val:elem){
            sb.append(val);
        }
    }
    return sb.toString();
    }
}