import java.util.ArrayList;
import java.util.Arrays;

public class PairsWithSumIn_DLL{

    static class Node{
        
        int val;
        Node next;
        Node prev;

        Node(int val){
            this.val=val;
        }

        Node(int val,Node next,Node prev){

            this.val=val;
            this.next=next;
            this.prev=prev;
        }

    }
    public static void main(String[] args){

            int[] arr={1,1,1,2,2,3};
            int target=5;

            Node head=new Node(arr[0]);
            Node prev=head;
            
            for(int i=1;i<arr.length;i++){
                Node curr=new Node(arr[i],null,prev);

                prev.next=curr;
                prev=curr;
            }

            ArrayList<ArrayList<Integer>>list=new ArrayList<>();
            
            // Using the Nested loops - O(N^2) ,S.C - O(N)
            /* 
            Node temp1=head;
            
            while(temp1!=null){
                Node temp2=temp1.next;
                while(temp2!=null&&(temp1.val+temp2.val)<=target){
                    
                    if((temp1.val+temp2.val)==target){
                        ArrayList<Integer>l=new ArrayList<>();
                        l.add(temp1.val);
                        l.add(temp2.val);
                        list.add(l);
                    }
                    
                    
                    temp2=temp2.next;
                }
                temp1=temp1.next;
            }
            */

            // Using 2-pointers apraoch 

            Node left=head;
            Node right=head;

            while(right.next!=null){
                     right=right.next;
            } 

            while(left.val<right.val){

                int sum=left.val+right.val;

                if(sum==target){
        
                    System.out.println("[" + left.val + "," + right.val + "]");

                    left=left.next;
                    right=right.prev;
                }
                else if(sum>target){
                    right=right.prev;
                }
                else{
                    
                    left=left.next;
                }
            }

         /* 
            for(ArrayList<Integer> i:list){
                System.out.print("[");
                for(Integer j:i){
                    System.out.print(","+j);
                }
                System.out.println("]");
            }
            */

             head=removeDuplicates(head);
             printList(head);     
    }

    static Node removeDuplicates(Node head) {
    if (head == null || head.next == null)
        return head;

    Node i = head;
    Node j = head.next;

    while (j != null) {
        // Skip all duplicates
        while (j != null && i.val == j.val) {
            j = j.next;
        }

        // Connect next unique value
        i.next = j;
        if (j != null)
            j.prev = i;

        i = i.next;
        if (j != null)
            j = j.next;
    }

    return head;
}

static void printList(Node head){

    Node temp=head;
    while(temp!=null){
        System.out.print(temp.val+"->");
        temp=temp.next;
    }

    System.out.println("null");
}

    
}
