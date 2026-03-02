package practice;

import java.util.Arrays;

public class zerosegnation {
    public static void main(String args[]) {

        int a[] = {0, 1, 0, 1, 0}   ;
        int l = 0;
        int r = a.length - 1;

        while (l < r) {

            if (a[l] == 0) {
                l++;
            }
            else if (a[r] == 1) {
                r--;
            }
            else {
                // swap a[l] and a[r]
                int temp = a[l];
                a[l] = a[r];
                a[r] = temp;

                l++;
                r--;
            }
        }

        System.out.println(Arrays.toString(a));
    }
}
