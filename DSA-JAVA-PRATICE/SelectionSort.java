import java.util.*;
public class SelectionSort {
    static int[] selectionsort(int[]arr){
        for(int i=0;i<arr.length-1;i++){
            int last_index=arr.length-i-1;
            int start=0;
            int maxindex=max_element_index(arr, start,last_index); // to find the max value index
            swap(arr,maxindex,last_index); // to swap the vaalue
        }
        return arr;
    }
    static void swap(int[]a,int first,int second){
        int temp=a[first]; // to place the element in correct index
        a[first]=a[second];
        a[second]=temp;

    }
    static int  max_element_index(int []a,int start,int end){
        int max=start;  // to find the max value index
        for(int i=start;i<=end;i++){
            if(a[max]<a[i]){
                max=i;
            }
        }
        return max;
    }
    public static void main(String[]args){

        Scanner sc=new Scanner(System.in);
        int size=sc.nextInt();
        int[]arr=new int[size];
        for(int i=0;i<size;i++){ //input get from user
            arr[i]=sc.nextInt();
        }
        System.out.println(Arrays.toString(selectionsort(arr))); // to print the arr directly  wihout  call loop
    }
}