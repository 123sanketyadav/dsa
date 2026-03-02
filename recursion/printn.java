package recursion;

public class printn {
        public static void main(String args[]){
            int n =5;
            number(n);
            
        }
        static void number(int n){
            if(n==0){
                return;
            }
            if(n!=3){
                 System.out.print(n);
            }
           
            number(n-1);
        }
}
