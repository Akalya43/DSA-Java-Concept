package src;
import java.util.*;

public class InsertionSort {
    static int[] insertion_sort(int[]a){
        for(int i=0;i<a.length-1;i++){
            for(int j=i+1;j>0;j--){
                if(a[j-1]>a[j]){
                    swap(a,j,j-1); //to check the previous element to current element then swap
                }
                else{
                    break; // current element is correctly sorted then no need to check every
                    // element in the sorted array so to break the iteration
                }
            }
        }
        return a;
    }
    static void swap(int[]arr,int start,int second){
        int temp=arr[start];
        arr[start]=arr[second];
        arr[second]=temp;
    }
    public static void main(String[]args){
       int[]arr={1,-9,3,2,4};
       int[]result=insertion_sort(arr);
       System.out.println(Arrays.toString(result));
    }
}
