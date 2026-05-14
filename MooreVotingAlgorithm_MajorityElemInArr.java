
public class MooreVotingAlgorithm_MajorityElemInArr{
    public static void main(String[] args){
      int[] array={1,3,7,5,5,5,7};
      System.out.println(findMajor(array));
        
    }
    static int findMajor(int[] arr){
        //we know that the majority value will be lies more than the half of array
        //so we can easily return the half element in an array by sorting


        /*Arrays.sort(arr);
        return arr[arr.length/2];
        */


        //Or the best approach is using the hash map count the no.of occurences i.e.,frequency

        /*HashMap<Integer,Integer>map=new HashMap<>();
        for(int num:arr){
            map.put(num,map.getOrDefault(num,0)+1);
        }
        int count=0;
        int value=0;
        for(Map.Entry<Integer,Integer>entry:map.entrySet()){
                   if(entry.getValue()>count){
                    count=entry.getValue();
                    value=entry.getKey();
                   }
        }
        return value;
    }
        */


    //The Best And Most Optimised 99% On Leetcode is Moore's Voting Algorithm
    //this states that the most occured value in the array will be high chance to repeat even if we decrese the count value then it
    //doesnt matter,so count will be increases if the previous and current values are same and the value will be decreases 
    //if the prevous and current values are not same if the count will be 0 that means that there will be a value in array that
    // will be occured more , so that we initialize the value to candadate value and it will be the answer

    
    int count=0;
    int candidate=0;
    for(int num:arr){
        if(count==0){
            candidate=num;
        }
        if(num==candidate){
            count++;
        }
        else{
            count--;
        }
    }
    return candidate;
    
}
}
