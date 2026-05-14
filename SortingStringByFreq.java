import java.util.*;
class SortingByFreq{
    public static void main(String[] args){
        String str="treeabbba";
        System.out.println(frequencySort(str));
    }
    public static String frequencySort(String s) {
        // So in th ebelow approaches we add the value to map in list and priority 
        // queues we take the referce of the entry values in the list and queue
        // but not the copy of values But  , in bucket sorting we take the copy of 
        // valus and add them in buckets .............
        
        
        HashMap<Character,Integer>map=new HashMap<>();

        for(char ch:s.toCharArray()){

            map.put(ch,map.getOrDefault(ch,0)+1);
        }

    //Brute force apprroach Using the list -- O(N) ,S.C -O(N+M) , M=no.of uniqueval N-map.size()
    // In this appeoach we add teh freq to the ** hashmap and then we cant sort the map as it is
    // unordered on Built *** so we need to add to another list and sosrt them in descending
    // order and then retruve the data but we cant retureve the data as map it is still
    // unordered we ony sosrted the list on inserting the map freq so we need to 
    // make a insertins order as the list only as the list takes val and sorted ok 
    // so based on this we are retrieveing the ths same values ****** List stores the referces
    // of the values in map (not copy) Means the list is modifying the original values *******
    // so **** The list does not directly contain only characters or only values.
    // It contains both together as key-value pairs ****. whne we try to make as "list.get(0)"
    // then it gives the o/p ->" Map.Entry<Character, Integer> " ,so for that we need to 
    // list stores the key-value pairs if we acces like above givs thath and if we access like
    // " map.get(0).getKey() " it will gives that gives first entry value and hwere we 
    // dont know whcih character in ehich entry so it gies and it alos desnt gives the freq
    // so for that reasno we use the hash entry maps for the returval of data ......... 
/*
        StringBuilder result=new StringBuilder();


        List<Map.Entry<Character,Integer>>list=new ArrayList<>(map.entrySet());

        list.sort(Map.Entry.comparingByValue(Comparator.reverseOrder()));
        // Print
        for (Map.Entry<Character, Integer> entry : list) {
            char key=entry.getKey();
            int val=entry.getValue();// freq of val

            while(val!=0){
                result.append(key);
                val--;
            }
        }
        *\

        //Using the priority Queue  -- O(N+MlogM) ,S.C -O(N+M), M=no.of uniqueval N-map.size()
        // In this priority queue also we take the referce of values in map and 
        // then sort them up in a descending order and then again we have returveing the 
        // values through map for fast retrieval and adding to result ..........

        PriorityQueue<Map.Entry<Character,Integer>>pq=new PriorityQueue<>((a,b)->b.getValue()-a.getValue());

        pq.addAll(map.entrySet());

        while(!pq.isEmpty()){

            Map.Entry<Character,Integer>entry=pq.poll();

            char key=entry.getKey();
            int val=entry.getValue();

            while(val>0){
                result.append(key);
                val--;
            }
        }

        return result.toString();*/
        
        //Optimal Approach - O(N+M) - T.C , S.C - O(N) (Bucket Sorting)
        /*
        *              | Step          | Time         | Space        |
                       | ------------- | ------------ | ------------ |
                       | Frequency map | O(N)         | O(M)         |
                       | Buckets       | O(M)         | O(N)         |
                       | Result list   | O(N)         | O(N)         |
                       | **Total**     | **O(N + M)** | **O(N + M)** |

         */

         // In this appoach we find the freq of cahracters in a string and then hwere we
         // create the arr of fixed size for storing the values based ont he freq of idx
         // and length is the len of string as sometimes the strng have only one character
         // repeats len no.of times , so we create and bucket of lists in it as the
         // based ont the freq of character is stored in the list as we dont know how
         // many will have the sam freq so we just make add the list of buckets and then
         // and then store based on them adn then returve the data in bukcets but in storing
         // of bukets we need to create innerly a list as new and then add the value in it...
         //                                    frequencies ->       0   1    2     3   4
         // as we have "tree" it has                       buckt = [0   ,0   ,0   ,0   ,0]
         // and here we based on freq we add character--->          |    |    |     |    |
         //                                           list ->     null [t,r]  [e]  null  null
         // so heere it was likr this and we need the highest freq charater so for that
         // we will traverse the bucket in reverse order and hten add upto freq return it....

        
        List<Character>[] bucket=new List[s.length()+1];
        /*for(int i=0;i<=s.length();i++){
            bucket[i]=new ArrayList<>();
        }

        for(Map.Entry<Character,Integer>entry:map.entrySet()){
             char ch=entry.getKey();
             int freq=entry.getValue();

             bucket[freq].add(ch);
        }
        */

        for(char ch:map.keySet()){
            int freq=map.get(ch);

            if(bucket[freq]==null)
               bucket[freq]=new ArrayList<>();
            bucket[freq].add(ch);
        }

        char[] res=new char[s.length()];
        int idx=0;
        for(int i=s.length();i>=0;i--){
               if(bucket[i]!=null){
                   for(Character c:bucket[i]){
                       for(int j=0;j<i;j++){
                           res[idx++]=c;
                           
                       }
                   }
               }
        }

        return new String(res);

    }
}