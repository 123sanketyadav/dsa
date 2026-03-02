package practice;
import java.util.*;
public class powernumber {
    public static void main(String args[]){
        long a = 2;
        long b =32 ;
        // double f = Math.pow(a,b);
        // System.out.print(f);
        long ans =1;
        for(int i =0; i <b;i++){
            ans = ans * a;
        }
        long s = ans %10;
        System.out.print(s);
    }
}
