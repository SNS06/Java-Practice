import java.util.*;
public class PriorityQueueExample{
    public static void main(String[] args){
        //PriorityQueue<Integer>pq=new PriorityQueue<>(); defaultly the priotiy queue is min heap
        /*- If `a < b`, then `a - b` will be negative. The comparator considers `a` to be "less" than `b`,
         and it will be placed higher in the queue.
        - If `a > b`, then `a - b` will be positive. The comparator considers `a` to be "greater" than `b`, and it
         will be placed lower in the queue. */
         // PriorityQueue<Integer>pq=new PriorityQueue<>((a,b)->a-b);  ---Min-Heap --- Default
        PriorityQueue<Integer>pq=new PriorityQueue<>((a,b)->b-a);//Max-Heap
        pq.offer(29);
        pq.offer(18);
        pq.offer(23);
        pq.add(78);
        System.out.println("The root or highest value in queue is: "+pq.peek());
        System.out.println(pq.poll()+" ");
        System.out.println(pq.peek()+" ");
        System.out.println(pq);
        /*in above if we print the pq then it shows as [18,29,23,78] because the internal implementatuion of 
        priority queue is using the heap data structure.And heap ds says that only the minimum element will be at start of
        pritiy queue there is no guarantee that all the elements will be sorted only 1st element is sorted i.e.,min */
        //Inorder to print the elements in sortd order delete elment in priority queue and print as below
         while (!pq.isEmpty()) {
            
       System.out.println(pq.poll()+" ");

        }

        //If we dont want to delete elements instead we sort the elements and print those
         List<Integer>list=new ArrayList<>(pq);

         Collections.sort(list);
         System.out.println(list);
         //print the both above situaion the arraylist is empty() because in above we use poll operation so use this by commenting the above
    }
    
}
