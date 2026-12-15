import java.util.*;
// this is Order-Agnostic Binary Search, which works for both ascending and descending sorted arrays.
public class BinarySearch {
    static int binarsearch(int[]arr,int target){
        int start=0;
        int end=arr.length-1;
        boolean order_agnostic=arr[start]<=arr[end]; //this line to check the given array is ascending order its true to return otherwise false
        while(start<=end){
            int mid=start+(end-start)/2;
            if(target==arr[mid]){
                return mid;
            }
            if(order_agnostic){   // the given array is ascending this condition executed
                if(target<arr[mid]){
                    end=mid-1;
                }
                else if(target>arr[mid]){
                    start=mid+1;
                }
            }
            else{     //the given array is descending order to execute this block
                if(target<arr[mid]){
                    start=mid+1;
                }
                else if(target>arr[mid]){
                    end=mid-1;
                }
            }
        }
        return -1;// target is not found to return -1;
    }
    public static void main(String[]args){
        //int[]arr={-8,-2,0,3,5,10}; //this is ascending order of the arr elements
        int[]arr={10,5,3,0,-2,-8}; //this descending order of the array;
        int target=-22;
        System.out.println(binarsearch(arr,target));
    }
}
