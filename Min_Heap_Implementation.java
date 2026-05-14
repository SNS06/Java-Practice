import java.util.*;
public class Min_Heap_Implementation {
    
    public static void main(String[] args){
        Min_heap m = new Min_heap();

        m.initialize_heap();
        m.insert(19);
        m.insert(16);
        m.insert(25);
        m.insert(3);
        m.insert(6);
        m.insert(4);
        m.insert(12);
        m.insert(29);

        m.print_list();
        System.out.println(m.Min_val());
        System.out.println(m.isEmpty());
        m.extractMin();
        m.print_list();
        System.out.println(m.Min_val());
        System.out.println(m.check(0));        

    }
}

class Min_heap {
    ArrayList<Integer>list;
    void initialize_heap(){
        list = new ArrayList<>();
    }

    void insert(int elem){
       list.add(elem);

       heapifyUp(list.size()-1);
    }

    void set_value(int index,int new_val){
        
        if(isEmpty())
          return;

        int old_val = list.get(index);
        list.set(index,new_val);
        if(new_val<old_val)
           heapifyUp(index);
        else
           heapifyDown(index);

    }

    void extractMin(){
       if(isEmpty())
          return;

        int lastIdx = list.size()-1;
        Collections.swap(list,0,lastIdx);
        list.remove(lastIdx);
        heapifyDown(0);
    }

    int Min_val(){
        return isEmpty()?-1:list.get(0);
    }

    boolean isEmpty(){
        return list.isEmpty();
    }

    int length(){
        return list.size();
    }

    void heapifyUp(int index){

        while(index>0){
            int parent = (index-1)/2;

            if(list.get(index)<list.get(parent)){
                Collections.swap(list,index,parent);
                index = parent;
            }   
            else 
               break;

        }
    }

    void heapifyDown(int index){

        while(index<list.size()){
            int left_child = 2*index+1;
            int right_child = 2*index+2;
            int smallest_idx = index;

            if(left_child<list.size()&&list.get(left_child)<list.get(index))
               smallest_idx = left_child;
            if(right_child<list.size()&&list.get(right_child)<list.get(index))
               smallest_idx = right_child;

            if(smallest_idx!=index){
                Collections.swap(list,smallest_idx,index);
                index = smallest_idx;
            }
            else 
              break;
        }
    }

    boolean check(int index){

         // Recursive appraoch 
        if(index>=list.size())
          return true;

        int left = 2*index+1;
        int right = 2*index+2;

        if(left<list.size()&&list.get(left)<list.get(index))
           return false;
        if(right<list.size()&&list.get(right)<list.get(index))
           return false;
        
        return check(left)&&check(right);
        

        // Iterative appraoch

        /*for(int i=0;i<=(list.size()-2)/2;i++){

            int left = 2*i+1;
            int right = 2*i+2;

            if(left<list.size()&&list.get(left)<list.get(i))
              return false;
            if(right<list.size()&&list.get(right)<list.get(i))
              return false;

        }

        return true;*/
    }

    void print_list(){
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
        System.out.println();
    }
}
