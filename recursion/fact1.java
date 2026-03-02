package recursion;

public class fact1 {
    public static void main(String args[]){
        int n =5;
        int result= fact(n);
        System.out.println(result);
    }
    public static int fact(int m){
        int ans=1;
        for(int i =1; i<=m;i++){
            ans= ans*i;
        }
        return ans;
    } 
    
}
