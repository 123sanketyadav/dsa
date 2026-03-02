package stack;
import java.util.*;
public class exapmle2 {
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();
            s.push(10);
            s.push(20);
            s.push(30);
            System.out.println(s.peek());
            ///example 3
         s.pop();
         s.pop();
         s.pop();
         System.out.println(s.isEmpty());
          System.out.println(s.size());
    }
}
