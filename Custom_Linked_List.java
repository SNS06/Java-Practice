public class Custom_Linked_List {
    //initially declare head and tail as they can be used every where make public
    public Node head;
    public Node tail;
    //method for size of linked list
    public int size=0;
    private Custom_Linked_List(){
        this.size=0;
    }
   //class for creating a node
    private class Node{
        //the value to make modification
       int data;
       //next pointing to the next
       Node next;
      
    
    public Node(int data){
        //if data is given then referring to class data
        this.data=data;
    }
    //both data and the next element will be referred
    public Node(int data,Node next){
        this.data=data;
        this.next=next;
       }
    }
 //method for inserting the element at first
       public void insertFirst(int value){
        //creating value as new node 
        Node newNode=new Node(value);
        //for insert first the next of that node will be head 
        newNode.next=head;
        //apply the node as head due to it is first
        head=newNode;
        //check if there is no tail if not there ,then head and tail are equal
        if(tail==null){
            tail=head;
        }
        //size increases if insert a new value 
        size+=1;
       }
       //method for inserting value at last
    public void insertLast(int value){
        Node newNode=new Node(value);
        //check if there is no tail,if not there no tail then go to insertfirst mtd() ,bcz in that mtd() the value of tail is initialized
        if(tail==null){
               insertFirst(value);
               return;
        }
        //to insert last the tail after elem is new node 
       tail.next=newNode;
       //initialize tail as new node as it is inserted to be last
        tail=newNode;
        size+=1;
    }
    //for inserting at any position
    public void insert(int value,int index){
        //if the index is 0 then insert the value at last
        if(index==0){ 
          insertFirst(value);
          return;
        }
        //if index is size of linked list then insert the value at last
        if(index==size-1){
            insertLast(value);
            return;
        }
        try{
        //take a ponter to iterate the linked list for finding the index where we want to insert the value
        //initialize head as temp because if we use head then the position of head will changes so due to this we use a temorary variable
        Node temp=head;
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        //initialize the node and next index to insert the value
        Node newNode=new Node(value,temp.next);
        //before that index insert the value
        temp.next=newNode;
        size+=1;
    }
    catch(Exception e){
        System.out.println(e.getMessage());
    }

    }
    //delete the element at first position
    public int deleteFirst(){
             //befere we use temp due to if we use head then position be changes but here we use head bcz we want to delete the element head
              Node value=head.data;
              //head positon will given to the next value in linked list
              head=head.next;
              //after the deletion if head is null then tail is also initialize as null
              if(head==null){
                tail=null;
              }
              //size decreases bcz we delete the value
              size--;
              //return the value
              return value;
    }
    //used for getting a value at that particular index
    public Node get(int index){
        Node node=head;
        for(int i=0;i<index;i++){
              node=node.next;
        }
        return node;
    }
    //delete the value at any position
    public int delete(int index){
        if(index==0){
            return deleteFirst();
        }
        if(index==size-1){
            return deleteLast();
        }
        //get the previous value
        Node prev=get(index-1);
        //store it in a value
        int val=prev.next.data;
        //remove the value by pointing the previous value pointer to next value pointer of the value
        prev.next=prev.next.next;
        size--;
        return val;

    }
    //delete the value at last
    public int deleteLast(){
        //check if the value is first value and if then delete value at first
        if(size<=1){
            return deleteFirst();
        }
        //know the second last value as after deletion of last value then for pointing to null
        Node secondLast=get(size-2);
        //value is initialized to data at last
        int val=tail.data;
        //change the position of tail to before value
        tail=secondLast;
        //and initialize the value after tail is null,means the value is deleted
        tail.next=null;
        size--;
        return val;

    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.data+" ->");
            temp=temp.next;

        }
        System.out.println("Null");
    }
    public static void main(String[] args){
        Custom_Linked_List list=new Custom_Linked_List();
        list.insertFirst(45);
        list.insertLast(12);
        list.insert(76,3);
        list.insertLast(23);
        list.display();
        list.delete(2);
        list.display();
        list.deleteFirst();
        list.display();
        list.deleteLast();
        list.display();
    }
    
}
