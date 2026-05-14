public interface Inter {
       int run(int n);
}
class Intet1 implements Inter{
     
     @Override
     public int run(int n){
        if(n==0||n==1){
            return 1;
        }
        return n*run(n-1);
    }
    
}
class Intet{
   public static void main(String[] args){
    Inter i=new Intet1();
    System.out.println(i.run(5));

   }
}
