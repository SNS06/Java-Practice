public class Working_With_obj_val{
    static class Myobject{
        int data;
       
    }
    public static void main(String[] args){
        // In Java primitives are the passed and assigned by the values but the Referce types( i.e.,Objects) are passed and
        // assigned by the References. 
          
        // working with primitives
        // If we make in primitives b=a b will copy the value of it and if we change the b no affect on the a it is same 
        int a = 10;
        int b = a;
        b = 100;

        System.out.println(a);// 10

        // Working withMyobjects
        // In objects if we make q = p then the both p & q are refereced to the same object and if we change the q then 
        // automatically p chages ......

       Myobject p=new Myobject();
        p.data=10;
       Myobject q=p;
        q.data=100;
        System.out.println(p.data);// 100
    }
    
}
