public class Custon_DLL{
    public static class Node{

        int data;
        Node next;
        Node back;

        Node(int data){
            this.data=data;
            next=null;
            back=null;
        }

        Node(int data,Node next,Node back){

            this.data=data;
            this.next=next;
            this.back=back;
        }
    }
    
    public static void main(String[] args){

             int[] arr={1,5,8,9,10,8,6};

             Node head=new Node(arr[0]);

             Node prev=head;

             for(int i=1;i<arr.length;i++){//adding the arr values to the linked list

                 Node curr=new Node(arr[i],null,prev);

                 prev.next=curr;
                 prev=curr;
             }

             print(head);
             head=deleteFirst(head);
             print(head);
             head=deleteLast(head);
             print(head);
              head=deleteKthPosition(head,3);
             print(head);
            deleteNode(head.next);
             print(head);
              head=insertBeforeHead(head,45);
             print(head);
             head=insertBeforeTail(head,25);
             print(head);
              head=insertBeforeKthPosition(head,75,3);
             print(head);
            insetBeforeNode(head.next,19);
             print(head);
             head=reverseNode(head);
             print(head);
    }

    static void print(Node head){

        Node ptr=head;

        while(ptr!=null){
            System.out.print(ptr.data+" -> ");
            ptr=ptr.next;
        }
        System.out.println("null");
    }

    static Node deleteFirst(Node head){
        if(head==null||head.next==null)
            return null;

        Node prev=head;// assign the prev to head

        head=head.next;// move the head to next element

        head.back=null;// remove the pointer to head of backward and prev like head back to null

        prev.next=null;// and also remove the pointer of forward like prev nex to null

        return head;
}

static Node deleteLast(Node head){

    if(head==null||head.next==null)
       return null;

    Node tail=head;

    while (tail.next!=null) {//move till last
        tail=tail.next;
    }
   
    Node prev=tail.back;//assign the prev element to the tail before cuz we need to remove the tail , right..

    prev.next=null;//remove the pointer b/w tail and prev as prev next to the null
    tail.back=null;// and also remove the reverse pointer of tail to the prev as tail back to null
    

    return head;
}

static Node deleteKthPosition(Node head,int k){
    if(head==null)
       return null;

        int cnt=0;// take a cnt

        Node temp=head;// take a pointer to move

        while(temp!=null){// move till tamp is null
            
            cnt++;//count the values
            if(cnt==k)// if found the element to delete just break 
               break;
            temp=temp.next;// otherwise move next
        }

        Node prev=temp.back;// make prev to the back of temp (delete value)

        Node front=temp.next;// make front to the next of temp (delete value)

        if(prev==null&&front==null){// if found both  of prev and back to null means ther is one value we have so return head as null
              return null;
        }

        else if(prev==null){// if prev null measn deleet the first value

            deleteFirst(head);
        }

        else if(front==null){// if front null means deleter the last value i.e., tail

            deleteLast(head);
        }

        prev.next=front;// if above conditions not met then make prev of next to the front
        front.back=prev;// and front bak to the prev
        temp.next=null;// and stil the pointers of temp is assign to the prev and front so make next to null
        temp.back=null;// make back to the null

        return head;
}

static void deleteNode(Node temp){
    // guaranteed that it isnot head 
    if(temp==null)
        return;
    Node prev=temp.back;//make prev as the temp before
    Node front=temp.next;// make front as the temp next

    if(front==null){// if the front is null means it is the last node so delete the temp as prev next to null and 
        // also remve the temp of back to null.......
             prev.next=null;
             temp.back=null;
             return;
    }
    
    prev.next=front;// if its not the front then make prev of next ot the front 
    front.back=prev;// and front of back to the prev

    temp.next=null;// and also we need to remove the extra pointers as temp next ot null and back to null
    temp.back=null;
    
}

static Node insertBeforeHead(Node head,int val){
    if(head==null)// if no elements found then create a new node in ll
       return new Node(val);

     Node newHead=new Node(val, head, null);// make the prev and front as the null and head and thsi mtd returns the new node
     // and this new node is inserted before the head so called as the new head

    head.back=newHead;// after this remove the extra pointer as the before the head as new head and return the new head
    

    return newHead;
}

static Node insertBeforeTail(Node head,int val){
     if(head==null)
       return new Node(val);// if nothing then null return

    Node tail=head;// initially tail as head

    while(tail.next!=null){// move the tail to next

        tail=tail.next;
    }

    Node prev=tail.back;// and for inserting before tail make prev as before tail

    if(prev==null)// if prev is null means it is head 
       return insertBeforeHead(head, val);

    //elem.next=tail;
     //elem.back=prev;
     Node newNode=new Node(val, tail, prev);// again make new node as the next and prev as tail and prev

    tail.back=newNode;// and after extra pointers are make as the tail before will be our new inserted node
    prev.next=newNode;// and prev next should be the new node which to insert
   

    return head;

}

static Node insertBeforeKthPosition(Node head,int val,int pos){
     if(head==null)
       return new Node(val);// if null create a new node
       int cnt=0;
       Node temp=head;// take a temp as the head

       while(temp!=null){// move the temp

         cnt++;// cnt the posotions
         if(cnt==pos)// if equal then bresk
           break;
        
        temp=temp.next;
       }

       Node prev=temp.back;// and we ned to insert at particular position so , make the prev as back of temp and temp is at pos
       if(prev==null)// if prev null means it is head
          return insertBeforeHead(head, val);
        if(temp.next==null)//  ifnext null means it is tail
           return insertBeforeTail(head, val);

        Node neawNode=new Node(val, temp, prev);// create and add the prev and next pointers as the prev and temp

        temp.back=neawNode;// remove the pointers as temp before as new node and prev after as new node and return head....
        prev.next=neawNode;

        return head;


}

static void insetBeforeNode(Node elem,int value){
  //guaranteed that prev is not null or elem is not head cuz most of cases the head not changes
    if(elem==null)
      return;
    
    Node prev=elem.back;
    Node newVal=new Node(value, elem, prev);
    
    elem.back=newVal;
    prev.next=newVal;
    
}

static Node reverseNode(Node head){

    if(head==null||head.next==null)
       return head;

    Node prev=null;
    Node curr=head;

   

    while (curr!=null) {
        Node nextptr=curr.next;

        curr.next=prev;
        curr.back=nextptr;

        prev=curr;
        curr=nextptr;
    }

    return prev;
}

    
}
