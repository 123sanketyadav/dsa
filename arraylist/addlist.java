package arraylist;
import java.util.*;

public class addlist {
    public static void main(String args[]){
        ArrayList<Integer> sa= new ArrayList<>();
        sa.add(10);
        sa.add(20);
        sa.add(30);
        System.out.print(sa);
        int n = sa.size();
        System.out.print(n);
            System.out.println(sa.get(2));
          sa.remove(1);
          System.out.print(sa);
          sa.set(1,1010);
          System.out.print(sa);
          sa.add(50);
          for(int i =0; i<sa.size();i++){
            if(sa.get(i)==50){
                System.out.print("yes");
            }
          }
          for(int i =0; i<=sa.size();i++){
            sa.remove(i);
            }
             System.out.println(sa);
    }
    
}
