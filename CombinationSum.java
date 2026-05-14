import java.util.*;
class CombinationSum{
    public static void main(String[] args){
         int[] arr={2,3,5,7,11};
         int target = 11;
         combinationSum(arr,target);
    }
    public static void combinationSum(int[] candidates, int target) {
        
        // T.C - O(2^t * K) , t = target , k = len(arr) so in the other we do as 2^n n = len(arr)
        // for the taking of value onw time and for the taking yhe values indfinite times
        // we iterate upto the t times means if we have t = 10 and arr[0]=1 and we iterate 
        // and take the 10 upto euqls to target i.e., 10 times (target times) so we make the 
        // 2^t times iterate and k is len(arr) for each number we iterate upto the linght
        // and if len is 0 then we chek for the target and add to the list...........
        // arr = [2 , 3]  target = 5
        /*
                                 [] -> 5
                               /       \
                       pick 2          skip 2
                         /                \
               [2] -> 3                  [ ] -> 5 (now at index 1)
                /     \                     /     \
         pick 2    skip 2         pick 3     skip 3
           /         \               /          \
 [2,2] -> 1     [2] -> 3        [3] -> 2       [ ] -> 5 (index out of bounds)
    /     \                          /    \
pick2  skip2                 pick3   skip3
 /        \                      /        \
[2,2,2]->-1 [2,2]->1     [3,3]->-1   [3]->2
          (stop)                  (stop)     ...    
        */ 
        // so obsercve in the above recursion tree that evrytime we take the element cuz we have
        // given that duplicate values are allowed so we divide it as take the duplicate value
        // of it and not to take it like this we need to do for everything of taking and not
        // taking thne we reach at the last index and everytime we take the target and decrse
        // it to the number of curr idx we have and at the end if the target is 0 then we
        // hava a subsequence so add it to list otherwise dont add just return .....


        List<List<Integer>>list = new ArrayList<>();

        giveListsofAllCombo(0,candidates,target,new ArrayList<>(),list);

        for (List<Integer> i : list) {
           System.out.print("[");
           for (int j = 0; j < i.size() - 1; j++) {
                 System.out.print(i.get(j) + ",");
                }
           if (!i.isEmpty())
            System.out.print(i.get(i.size() - 1));
         System.out.println("]");
        }
    }

      public static void giveListsofAllCombo(int idx,int[] cand,int target,List<Integer>res,List<List<Integer>>list){

        if(idx==cand.length){// if length 
            if(target==0)// if target is 0 then add it to list
               list.add(new ArrayList<>(res));
            return;// return it means do if any iteration of recursuion remaninig
        }

         if(target>=cand[idx]){// move till the target is greater as if lesser then ath val in arr then we got the negative value which we dont want ....

            res.add(cand[idx]);// add the value at that idx
            giveListsofAllCombo(idx,cand,target-cand[idx],res,list);// again recursively take that same value for furthyure recusions.......
            res.remove(res.size()-1);// if the recursion is complete and we remove the last valuess
         }

         giveListsofAllCombo(idx+1,cand,target,res,list);// and for the remainig idx values of arr
    }
}
