package arraylist;
import java.util.*;
public class duplicate {
    public static void main(String args[]){

        int a[]= {1,2,3,2,4,4,5};
        ArrayList<Integer> list = new ArrayList<>();
            for(int i =0; i<a.length;i++){
                list.add(a[i]);
            }
            ArrayList<Integer> result = new ArrayList<>();
            for(int i =0 ; i<list.size();i++){
                if(!result.contains(list.get(i))){
                    result.add(list.get(i));
                }
            }
            System.out.print(result );
    }
}
