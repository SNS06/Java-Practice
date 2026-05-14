import java.util.*;
public class MergeSort {
    public static void main(String[] args){
       int[] a={83,49,23,5,2,45,345,2,42,1,3,1,3,5,46,5,5,43,2};
       int[] newArray=mergesort(a);
       System.out.println(Arrays.toString(mergesort(a)));
       HashSet<Integer>h=new HashSet<>();
       for(int num:newArray){
        h.add(num);
       }
       System.out.println(h);
       int mid=findMiddle(h);
       System.out.println(mid);
      /*  int index=0;
       int[] myArray=new int[newArray.length];
       for(int i=0;i<newArray.length;i++){

        if(newArray[i]!=newArray[index]){
               myArray[index]=newArray[index];
                index++;       
        }
        
       }
       for(int i=0;i<myArray.length;i++){
        System.out.print(myArray[i]+" ");
       }*/
    }

    static int[] mergesort(int[] arr){
    //if we find the on element then return that element to any of left or right
        if(arr.length==1){
            return arr;
        }

        //find middle element
        int mid=arr.length/2;
        //find the left and store all the left values in left array
        int[] left=mergesort(Arrays.copyOfRange(arr,0,mid));
        //find the rigth and store all the right values in right array
        int[] right=mergesort(Arrays.copyOfRange(arr,mid,arr.length));
        //return the merging of both left and right arrays
        return merge(left,right);
    }

    static int[] merge(int[] first,int[] second){
        //create an array of both merged arrays , so that to return it
        int[] mix=new int[first.length+second.length];
        //initialize variables
        int i=0;
        int j=0;
        int k=0;
        //check the two arrays and take two pointers i and j and move those in two arrays if any of element found to be
        //smller then add it to the mix array and increse the k ie.,the index for mix array 
        while(i<first.length&&j<second.length){
            if(first[i]<second[j]){
                mix[k]=first[i];
                i++;
            }
            else{
                mix[k]=second[j];
                j++;
            }
            k++;
        }
        //sometimes it may be possible that the one array length is greater than other array , so inorder to make 
        //this we will check the two arrays by i where it starts from 0 and with j also.
        //check for first array if there are any valurs left
        while(i<first.length){
            mix[k]=first[i];
            //increse the i and k values
            i++;
            k++;

        }
        //check for second array if any values left
        while(j<second.length){
            mix[k]=second[j];
            j++;
            k++;
        }
        //return mix i.e.,resultant merge array
        return mix;
    }
    static int findMiddle(HashSet<Integer>hSet){
        ArrayList<Integer>l=new ArrayList<>(hSet);
        int middle=l.size()/2;
        int value=l.get(middle);
        return value;
    }
}
