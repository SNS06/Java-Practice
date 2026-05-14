// Online Java Compiler
// Use this editor to write, compile and run your Java code online
import java.util.*;
class Graph{
    Map<Integer,List<Integer>>map;
    public static void main(String[] args) {
        Graph g = new Graph();
        
        g.addNode(1);
        g.addNode(2);
        g.addEdge(1,2);
        g.addEdge(1,3);
        g.addEdge(2,4);
        g.addEdge(2,5);
        g.addEdge(3,1);
        g.addEdge(3,4);
        g.addEdge(4,2);
        g.addEdge(4,3);
        g.addEdge(4,5);
        g.addEdge(5,2);
        g.addEdge(5,4);
        
        g.printList();
        System.out.println(g.delNode(5));
        g.printList();
        System.out.println(g.delEdge(4,3));
        g.addNode(9);
        g.printList();
        g.addNode(7);
        g.addEdge(6,8);
        g.addNode(5);
        g.printList();

        int V = 9;
        int cnt = 0;
       boolean[] visited = new boolean[V+1];

      for (int i = 1; i <=V; i++) {
         
          if(!visited[i]){
            cnt++;
            g.traversal(i,visited);
          }
      }

       System.out.println("Connected components:"+cnt);
        
    }
    
   Graph(){
       map = new HashMap<>();
   } 
   
   void addNode(int val){
       map.putIfAbsent(val,new ArrayList<>());
   }
   
   void addEdge(int from,int to){
       map.putIfAbsent(from,new ArrayList<>());
       map.get(from).add(to);
   }
   
   boolean delEdge(int sr,int dest){
       if(map.containsKey(sr)){
           if(map.get(sr).contains(dest)){
               map.get(sr).remove(Integer.valueOf(dest));
               return true;
           }
       }
       return false;
   }
   boolean delNode(int node){
       if(map.containsKey(node)){
          map.remove(node);
          for(Integer key:map.keySet()){
            if(map.get(key).contains(node))
                map.get(key).remove(Integer.valueOf(node));
          }
          return true;
       }
       return false;
   }
   
   void printList(){
       for(Integer node:map.keySet()){
           System.out.print(node+" -> { ");
           for(int elem:map.get(node)){
               System.out.print(elem+" ");
           }
           System.out.println("}");
       }
   }

    void traversal(int start,boolean[] visited){

        Queue<Integer>q = new LinkedList<>();

        q.offer(start);
        while(!q.isEmpty()){

            int node = q.poll();
            if(map.get(node)!=null){
            for(int i:map.get(node)){
                if(!visited[i]){
                    visited[i] = true;
                    q.offer(i);
                }
            }
            }
        }
    }
}
