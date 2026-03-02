package recursion;

public class num {
        public static void main(String agrs[]){
            int n =6 ;
            num(n);
        }
        static void num(int n){
            if(n==0){
                return ;
            }
            System.out.print(n);
            num(n-1);
        }
}
