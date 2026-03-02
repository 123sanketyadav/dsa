package recursion;

import java.util.Arrays;

public class reversestring {
    public static void main(String args[]){
        String s[] ={"h","e","l","l","o"};
        rev(s);
        
    }
    public static void rev(String s[]){
        int l =0;
        int r= s.length-1;
        while(l<r){
            swap(s, l, r);  
            l++;
            r--;
        }
        System.out.print(Arrays.toString(s));
    }
    public static void  rev1(String s[]){
        StringBuilder sb = StringBuilder(s);
        sb.reverse();
        System.out.print(sb);
    }
}
