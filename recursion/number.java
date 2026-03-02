package recursion;

public class number {
    public static void main(String args[]){
        int n =1 ;
        num(n);

    }
    static void num(int n){
         if (n > 5) {
            return;
        }
        System.out.print(n+" ");
        num(n+1);
    }
}
