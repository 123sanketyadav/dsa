package recursion;
import java.util.*;
public class arraysorted {
    public static void main(String args[]){
     //  sort1();
       int a[]={1,2,3,4};
       System.out.print(sorted1(a,0));

    }
    public static void sort1(){
         ArrayList<Integer> a= new ArrayList<>();
        a.add(10);
        a.add(20);
        a.add(30);
        System.out.print(a);
        boolean f=true;
        for(int i=0; i>a.size();i++){
            if(a.get(i)>a.get(i+1)){
                f= false;
                break;

            }
        }
        if(f==true){
            System.out.print("sorted");
        }
        else{
             System.out.print("not sorted");
        }
    }
    public static boolean sorted1(int arr[], int i){
        if(arr.length-1==i){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return sorted1(arr,i+1);

    }
    
}
