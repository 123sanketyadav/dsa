package practice;

import java.util.Arrays;

public class twosum {
    public static void main(String args[]) {
        int a[]={2,7,11,15};
        int  l =0;
        int h = a.length-1;
        int t =9;
        while(l<h){
            int s = a[l]+a[h];
            if(s==t){
                System.out.print(l+" "+h);
                break;
            }
            else if(s<t){
                l++;
            }else{
                h--;
            }
        }
    }
}