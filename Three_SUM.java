import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
public class Three_SUM {
    public static void main(String[] args){
           int[] a={1,4,1,4,1,4,1,4,4,0,0,0,0,2,3,4,1,2,-1,-2,-3,-1,3,7};
           System.out.println(sum(a,5));
    }
    static List<List<Integer>> sum(int[] arr,int target){
        List<List<Integer>>list=new ArrayList<>();
        //BY USING TWO-POINTER APPROACH
        //given array as [2,5,2,3,1,-1,8,5,3,2,1]
        //sort the array for traversing linerly
        Arrays.sort(arr);
        //after sorting array will be as [-1,1,1,2,2,2,3,3,5,5,8] and target as 5
        //                                 i j                 k
        //then its time to traverse keep position of i as start and j as next to i and k will be at last
        //find new target i.e.,tar=target-arr[i] bcz we know that arr[i]+arr[j]+arr[k]=target so in this approach we need to 
        //find the new target and search for two values that add upto got new target
        //so tar=5-(-1)=6 and we need to find the nos that sum upto 6 and 1+8==6 x so it should be greater so decrease the k value
        //k--; and if it will be lesser then increase the j value , add 1+5==6 v so return the list of [-1,1,5] in the list
        //Repeat this process till j<k and increase the position of i and again do the same process of adding and find the answer
        for(int i=0;i<arr.length;i++){
            if(i==0||arr[i]!=arr[i-1]){
            int new_target=target-arr[i];
            int j=i+1;
            int k=arr.length-1;
            while(j<k){
                if(arr[j]+arr[k]==new_target){
                    list.add(Arrays.asList(arr[i],arr[j],arr[k]));
                    //neglect the duplicates
                    while(j<k&&arr[j]==arr[j+1]){
                        j++;
                    }
                    while(j<k&&arr[k]==arr[k-1]){
                        k--;
                    }
                    //again modify
                    j++;
                    k--;
                }
                else if(arr[j]+arr[k]<new_target){
                    j++;
                }
                else{
                    k--;
                }
            }
            }
        }
        return list;

    }
    
}
