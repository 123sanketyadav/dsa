package stack;
import java.util.*;

public class invalid {
    public static void main(String args[]){
    Stack<Character> st = new Stack<>();

            String s ="()())";
            for(int i =0 ; i<s.length();i++){
                char ch = s.charAt(i);
                if(ch == '('){
                   st.push(ch);
                }else{
                    if(st.isEmpty()){
                        System.out.print("not valid");
                        return;
                    }
                    st.pop();
                }
            }
            if(st.isEmpty()){
                 System.out.print("valid");
            }
            else{
                 System.out.print("not valid");
            }
        }
    
}
