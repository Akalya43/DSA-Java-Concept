import java.util.*;
public class MergeSort {
    static int[]mergesort(int[]arr){
        if(arr.length==1){
            return arr;
        }
        int mid=arr.length/2;
        int[]left=mergesort(Arrays.copyOfRange(arr,0,mid)); //left sub arrary soretd using recursion
        int[]rigth=mergesort(Arrays.copyOfRange(arr,mid,arr.length)); // rigth subarrary soretd using recursion
        return merge(left,rigth);//merge both arrary
    }
    static int[]merge(int []first,int[]second){
        int[]mer=new int[first.length+second.length];
        int i=0;
        int j=0;
        int index=0;
        while(i<first.length &&j<second.length){
            if(first[i]<second[j]){
                mer[index]=first[i];
                i++;
            }
            else{
                mer[index]=second[j];
                j++;
            }
            index++;
        }
        while(i<first.length){
            mer[index]=first[i];
            i++;
            index++;
        }
        while(j<second.length){
            mer[index]=second[j];
            j++;
            index++;
        }
        return mer;
    }
    public static void main(String[]args){
        int[]arr={9,2,1,10,5,8};
        int []res=mergesort(arr);
        System.out.println(Arrays.toString(res));
    }
}
