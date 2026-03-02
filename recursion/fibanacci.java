package recursion;
public class fibanacci {
    public static void main(String args[]){
         int n =5;
              // System.out.println(fib(n)); 
              fib2(n);

    }
    public static int fib(int n){
        if(n==0){
            return 0;
            }
            if(n==1){
                return 1;
            }
            int fin1= fib(n-1);
            int fin2=fib(n-2);
            int fibn=fin1+fin2;
            return fibn;
}
public static void fib2(int n) {
    int a = 0;
    int b = 1;

    System.out.print(a + " " + b + " ");

    for (int i = 2; i < n; i++) {
        int c = a + b;
        System.out.print(c + " ");
        a = b;
        b = c;
    }
}
}
