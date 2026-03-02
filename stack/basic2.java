package stack;
import java.util.*;

public class basic2 {
    public static void main(String args[]){
        Stack<Integer> s = new Stack<>();

        s.push(10);
        s.push(20);
        s.pop();
        System.out.println(s.peek());
       for (int i = s.size() - 1; i >= 0; i--) {
    System.out.print(s.get(i));
}

    }
    
}
