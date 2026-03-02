public class count1 {

    public static void main(String[] args) {
        int n[] = {1,1,1,1,1,2,3,4};
      System.out.print(countDown(n, 0));
    }

    public static void countDown(int[] n, int i) {
        // base case
        if (i == n.length) {
            return;
        }

       

     
        countDown(n, i + 1);
        if(n[i]==1){
            return count++;
    }
}
