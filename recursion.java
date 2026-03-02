class Solution {

    public static void main(String[] args) {
        int n=3;
        recur(n);
    }
    public static void recur(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        recur(n-1);
      System.out.println(n + " ");
    }
}
