public class javap {
    public static void main(String[] args) {
            String s="Hello EveryBody";
            System.out.println(reverse(s));    
    }
    static String reverse(String str){
        String newString=new String();
        for(int i=str.length()-1;i>=0;i--){
            if(str.charAt(i)==' '){
                continue;
            }
            newString+=str.charAt(i);

        }
        return newString;
    }
}
