package arraylist;

import java.util.*;

public class removeodd {
    public static void main(String args[]){
        ArrayList<Integer> s= new ArrayList<>(Arrays.asList(10,20,4,3,7));
       ArrayList<Integer> result= new ArrayList<>();
       for(int i =0 ; i<s.size();i++){
        if(s.get(i)%2!=0){
            result.add(s.get(i));
        }
       }
       System.out.print(result);

    }
    
}
