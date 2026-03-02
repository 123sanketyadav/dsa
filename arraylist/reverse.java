package arraylist;
import java.util.*;
public class reverse {
    public static void main(String args[]){
        ArrayList<Integer> s = new ArrayList<>(Arrays.asList(10,20,30,40));
        for(int i = s.size()-1; i>=0;i--){
            System.out.println(s.get(i));
        }
         
    }
    
}
