import java.util.*;
// arraylist to get the input from the user
public class Arraylist {
    /*static int sum(ArrayList<Integer>arr){
      int total=0;
      for(int j=0;j<arr.size();j++){
          total+=arr.get(j);
      }
      return total;
    }*/
    static int max(ArrayList<Integer>arr){
        int max=0;
        for(int i=0;i<arr.size();i++){
            if(max<arr.get(i)){
                max=arr.get(i);
            }
        }
        return max;
    }
    static int min(ArrayList<Integer>arr){
        int min=Integer.MAX_VALUE;
        for(int j=0;j<arr.size();j++){
            if(min>arr.get(j)){
                min=arr.get(j);
            }
        }
        return min;

    }
    public static void main(String[]args){
        Scanner in=new Scanner(System.in);
        System.out.println("Enter the arraylist size:");
        int size=in.nextInt();
        ArrayList<Integer> elements=new ArrayList<>();
        for(int i=0;i<size;i++){
            elements.add(in.nextInt());

        }
        System.out.println("maximum element:"+max(elements));
        System.out.println("minimum element:"+min(elements));

    }
}
