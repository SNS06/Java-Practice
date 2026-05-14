import java.io.BufferedReader;
import java.io.InputStreamReader;

public @interface Inter{
    int run(int a,int b);
    void display(int a,int b);
}

class Demo implements Inter{
    @Override
    public int run(int a,int b){
        return a+b;
    }
    public void display(int a,int b){
        System.out.println(run(a,b));
    }
    public static void main(String[] args){
     
        BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
        int n1=Integer.parseInt(br.readLine());
        int n2=Integer.parseInt(br.readLine());
        Inter i=new Demo();
        i.display(n1,n2);
       
    }
}
