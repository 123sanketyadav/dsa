package recursion;

public public class PrintSubsetsLoopx {
    public static void main(String[] args) {

        int[] a = {4, 5, 6};
        int n = a.length;

        int totalSubsets = 1 << n; // 2^n

        for (int mask = 0; mask < totalSubsets; mask++) {

            System.out.print("[ ");

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {
                    System.out.print(a[i] + " ");
                }
            }

            System.out.println("]");
        }
    }
}
 {
    
}
