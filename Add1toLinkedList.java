import java.util.*;
import java.lang.*;
import java.io.*;

class Add1toLinkedList
{
    static class ListNode {
    int val;
    ListNode next;

    ListNode() {
        val = 0;
        next = null;
    }

    ListNode(int data1) {
        val = data1;
        next = null;
    }

    ListNode(int data1, ListNode next1) {
        val = data1;
        next = next1;
    }
	
}

 
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		int[] arr={9,9,9,2,2,2,2,9};
		ListNode head=new ListNode(arr[0]);
		ListNode temp=head;
		
		for(int i=1;i<arr.length;i++){
		      
		      ListNode elem=new ListNode(arr[i]);
		      
		      temp.next=elem;
		      temp=temp.next;
		      
		}
		printList(head);
		
		// Brute force approach - O(3N) ,S.C - O(1)
		// In this we have a value as the 1 -> 5 -> 9 and we need to add the value to it and for that we can only add as 1 5 9
		//                                                                                                                 + 1 
		//                                                                                                               1 6 0
		// here we can add only from last , but observe that we cannot mveo in a reverse direction of linked list we can move only
		// from first to the last and so for that we will reverse the list as 9 5 1 and take each value in it as we take 9 and add
		// 1 to it we got 10 which is greater so make the carry to 1 (as this is we add to values) and again add this carry to the
		// 5+1 = 6 so here observe that the value is < 10 so make carry as 0 no need of any furthur looking , simply return upto 
		//the list ,.........  It returns as the 0 -> 6 -> 1 , and here we want result as reverse so again rverse it 1 -> 6 -> 0..
		//And in some cases as 9 -> 9 -> 9 here we got atlast carry as 1 in that case we need to add 1 more value and instead
		// of adding to last we reverse it and add at head ............

		/* 
		head=reverseList(head);
		int carry=1;// take the carry 
		temp=head;
		
		while(temp!=null){// iterate over ll
		    
		    int value=temp.val+carry;// add to the value
		    
		    if(value<10){
		        temp.val=value;
		        carry=0;
		        break;// no need of checking return it
		    }
		    else{
		        temp.val=0;
		        carry=1;
		    }
		    temp=temp.next;
		}
		head=reverseList(head);// again reverse it
		
		if(carry==1){// add extra value
		    
		    ListNode node=new ListNode(1);
		    node.next=head;
		    head=node;
		}
		
		
		
		printList(head);
		*/

		// Optimal approach -  O(N) ,S.c - O(1) - Recursion approach
       // In this we cant move in linked list from the reverse order and we need to do in a T.C of 'n'
	   // and for that we use the recursion - **** Which goes in a reverse direction also *******
	   // means the recursion goes in the stragin way and then returns the carry each time of 0 or 1
	   // Here we traverse the entire linked list once and when the val becomes null then we return the
	   //carry as 1 as we need to add the vaue to 1 ** Hre we do 2 passes -> 1. This is for traversing the
	   // enture likedlist upto null , 2. This is fro thte adding carry over the each value .....*****
	   // and also we need to add that carry to the value and chek it is under 10 then return carry
	   // as 0 otherwise return carry as 1............

		int carry = helper(head);

	    if(carry==1){
			ListNode node=new ListNode(1);
			node.next=head;
			head=node;
		}

		printList(head);

		
	}

	static int helper(ListNode temp){

		if(temp==null)
		   return 1;//return carry intitially as 1

		int carry=helper(temp.next);

		// adding the carry value

		temp.val=temp.val+carry;
		if(temp.val<10)
		   return 0;
		temp.val=0;
		return 1;

	}
	
	static void printList(ListNode head){
	    
	    ListNode temp=head;
	    
	    while(temp!=null){
	        
	        System.out.print(temp.val+" -> ");
	        temp=temp.next;
	    }
	     System.out.println("null");
	}
	
	
	static ListNode reverseList(ListNode head){
	    
	    ListNode prev=null;
	    ListNode temp=head;
	    
	    while(temp!=null){
	        
	        ListNode nextval=temp.next;
	        
	        temp.next=prev;
	        prev=temp;
	        temp=nextval;
	    }
	    
	    return prev;
	}
}