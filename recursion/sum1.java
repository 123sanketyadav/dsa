package recursion;
public class sum1 {
    public static void main(String args[]){
        int n[] ={2,3,4};
        int i =0;
        int sum =0;
        System.out.print(sum1(n,i,sum));

    }
    static int sum1(int n[],int i,int  sum){
        if(i==n.length){
            return 0;
        }
        int f = sum+n[i];
        int f2 = n[i]+sum1(n,i+1);
        return f+f2;

    }
}
