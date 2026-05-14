class CustomLinkedList{
   public static class ListNode{
        
        int data;
        ListNode next;
        
        ListNode(){//default constructor
            data=0;
            next=null;
        }

        ListNode(int data){//single constructor
            this.data=data;
            next=null;
        }

        ListNode(int data,ListNode next){//double constructor
            this.data=data;
            this.next=next;
        }


    }

    public static void main(String[] args) {
        int[] arr={88,45,32,67};

        ListNode head=new ListNode(arr[0]);//assign the 0th value as head
        ListNode mover=head;

        for(int i=1;i<arr.length;i++){

            ListNode temp=new ListNode(arr[i]);

            mover.next=temp;
            mover=temp;

        }
        System.out.println("printing the list");
        printList(head);

        System.out.println("finding len of the list");
        FindLenLL(head);

        System.out.println("searching in the list");
        SearchLL(head,45);

        System.out.println("After inserting the 96 at start of LL ");
        head=InsertAtbegin(head,96);
       printList(head);

       System.out.println("after insert the 26 at last of LL ");
        head=InsertAtLast(head,26);
       printList(head);

       System.out.println("after insert the 12 at 3 position ");
        head=InsertAtKthPosition(head,3,12);
       printList(head);

       System.out.println("after deleting the first number in LL ");
       head=deleteAtbegin(head);
        printList(head);

        System.out.println("after delete then last value in LL ");
        head=deleteAtlast(head);
        printList(head);
        
        System.out.println("After delete the 1st value in LL ");
         head=deleteAtKposition(head,1);
        printList(head);

        System.out.println("revresal working");
         head=HowWorksReversal(head);
        printList(head);
    }

    static void SearchLL(ListNode head,int se){
        //convert the int to node
        if(head==null)
          return ;
        
        boolean found=false;

        ListNode temp=head;//dont use the head it will tampers the liked list

        while (temp!=null) {

            if(temp.data==se){
              found=true;
              break;
            }
            temp=temp.next;
        }

        if(found)
          System.out.println(se+" is Found");
        else
          System.out.println(se+" is not Found");
    }
    static void FindLenLL(ListNode head){

        ListNode temp=head;
        int cnt=0;

        while(temp!=null){
            temp=temp.next;
            cnt++;//cnt the numbers in linked list
        }

        System.out.println("len of LL is : "+cnt);
    }
    
    static void printList(ListNode head){
         //printing the list
        ListNode temp=head;//start from a head
        while(temp!=null){
            System.out.print(temp.data+" -> ");//print each occurence
            temp=temp.next;
        }
        System.out.println("null");//at last the null
    }

    static ListNode InsertAtbegin(ListNode head,int val){

        //we need to insertat beginning

        //convert the int to listnode
       // ListNode X=new ListNode(val);// we cant directly add the value to ll cause it is a type ListNode so weconvert to it..

       // X.next=head;
       //head=X;
       ListNode temp=new ListNode(val,head);// to insert a begin just we have a mtd to assign the next so for 
       // inserting the new at first just give to that mtd the next was the head ..... and return the value as the head....

       return temp;

    }

    static ListNode InsertAtLast(ListNode head,int val){
        if(head==null)// if null it is first value
          return new ListNode(val);
        ListNode elem=new ListNode(val);// convert it node

        ListNode temp=head;//assign to head

        while(temp.next!=null){//move temp till null
            temp=temp.next;
        }
        //if null finds then loop breks and temp at the last value and assign the next of temp to val and next ot null..
        temp.next=elem;
        elem.next=null;

        return head;

    }

    static ListNode InsertAtKthPosition(ListNode head,int k,int elem){

              if(head==null){//if null then add the value
                if(k==1)
                  return new ListNode(elem);
                return null;
              }

              if(k==1)//to insset at first it same as begin so cll theat mtd
                return InsertAtbegin(head, elem);
             
                ListNode temp=head;
                //ListNode prev=null;
                
                int cnt=0;

                while (temp!=null) {
                    
                    cnt++;//cnt the occurences
                   /*  if(cnt==k){
                       prev.next=value;
                       value.next=temp;
                    }

                    prev=temp;
                    temp=temp.next;
                    */
                    if(cnt==k-1){// if found the before value then we need to add next ot it and creste a node 
                        // add next of temp to the value like value next ponter is the next of temp and then temp next to val..
                        ListNode value=new ListNode(elem);
                        value.next=temp.next;
                        temp.next=value;
                       break;
                    }

                    temp=temp.next;
                }

                return head;
    }

    static ListNode deleteAtbegin(ListNode head){
        if(head==null) return head;//if null retrun null

       head=head.next;//to deleter at begin just asign the head ponter to next element

       return head;

    }

    static ListNode deleteAtlast(ListNode head){

        if(head==null||head.next==null)
          return null;//if null or one element presents then nul returns
        
        ListNode temp=head;
        while (temp.next.next!=null) {
             
            temp=temp.next;//till last move the pointer
        }

        temp.next=null;//the temp is currently at the before before val of null so we need to deleter only the before
        // so assign teh before before next to null then before value is deleted or taken by the garbage colector in java..
        return head;
    }

    static ListNode deleteAtKposition(ListNode head,int k){

        if(head==null)
          return null;//if null return null

        if(k==1)//if one value then delete it
          return deleteAtbegin(head);
        
        ListNode temp=head;
        ListNode prev=null;// take a prev poitner to deleter the value at k
        int cnt=0;

        while(temp!=null){

            cnt++;
           
            if(cnt==k){// if the temp reaches to the k position then prev next is asssing to the next to next of it
                // means the temp is deleted
                prev.next=prev.next.next;
                break;
            }

            prev=temp;//if not found k then make the prev as temp and increse the temp
            temp=temp.next;
        }

        return head;

    }

    static ListNode HowWorksReversal(ListNode head){
      ListNode slow=head;
      ListNode fast=head;
      //find the middle of lilnked list
            while(fast!=null&&fast.next!=null){

           slow=slow.next;
           fast=fast.next.next;
      }

     
      // reverse the half part
      ListNode prev=null;

      while(slow!=null){
        ListNode curr=slow.next;

        slow.next=prev;
        prev=slow;
        slow=curr;
      }
      
      //here after revrsal also the one element in the list remains such as we hav
      // 4 -> 3 -> 6 -> 9 -> null
      // we reverse from the 6 -> 9 it becomes the 9 -> 6 -> null means here we make next of 6 to null
      // so the lsit will prints upto the null cause the linked list thinks as the start is head and
      // end will ne the null , so the 9 -> 6 -> null becomkes the another list ...... in noremal
      // the list we prints it prints as the 4 -> 3 -> 6 -> null .........
      return head;

    }


}