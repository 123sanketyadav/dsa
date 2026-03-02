package stack;
class basic {
    public static void main(String[] args) {

        int[] stack = new int[3]; 
        int top = -1;

        
        stack[++top] = 10;
        stack[++top] = 20;
        stack[++top] = 30;

      int sum =0;
        for (int i = top; i >= 0; i--) {
            sum = sum+ stack[i];
         System.out.println(stack[i]);
        }
        System.out.println(sum);
    }
}
