package recursion;

public class facto1 {
    public static void main(String args[]){
        int n =5;
        int s = fact(n);
        System.out.print(s);

    }
    static int fact(int n){
        if(n==1){
            return 1;

        }
        return n* fact(n-1);
    }
}
