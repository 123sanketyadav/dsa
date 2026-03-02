package stack;
import java.util.Stack;

class barcket {
    public static void main(String[] args) {
        String s = "()(())";
        Stack<Character> st = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch == '(') {
                st.push(ch);
            } else {
                st.pop();
            }
        }

        if (st.isEmpty()) {
            System.out.println("Valid");
        } else {
            System.out.println("Invalid");
        }
    }
}
