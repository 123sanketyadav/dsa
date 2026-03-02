package recursion;
import java.util.*;
public class goodmorning {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
            msg(n);
    }
    public static void msg(int n ){
        if(n==0){
            return;
        }
        System.out.println("Good morning to all");
        msg(n-1);

    }
}
