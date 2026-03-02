package arraylist;
import java.util.*;

public class basic {
    public static void main(String args[]){
        ArrayList<Integer> list = new ArrayList<>();

        //add element
        list.add(22);
        list.add(33);
        list.add(55);
        list.add(66);
        System.out.println(list);

        //get eleemnt
        int a = list.get(2);
        System.out.println(a);

        // add elemtn
        list.add(0,444);
         System.out.println(list);

         //set elemnt matlb pahle se eek element rakha hua h usse change krna 
         list.set(2,3223);
          System.out.println(list);

          //delete elemnt
          list.remove(0);
           System.out.print(list);

           // size of list
           int n = list.size();
            System.out.println(n);

            //loops on array
            for(int i=0; i<list.size();i++){
                System.out.print(list.get(i)+" ");
            }
            /// sort the liat
            Collections.sort(list);
            System.out.println(list);
    }
    
}
