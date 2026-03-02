package stack;
import java.util.*;
public class example3 {
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();
            s.push(10);
             s.push(20);
              s.push(100);
               s.push(70);
                s.push(33);
                int counter =0;
                while(!s.isEmpty()){
                    s.pop();
                    counter++;
                }
                    System.out.println(counter);
    }
}
