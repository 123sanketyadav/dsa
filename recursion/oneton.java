package recursion;

public class oneton {
    public static void main(String args[]){
        int n = 5;
        int x =1;
        print(x,n);

    }
    static void print(int  x , int n){
        if(x>n){
            return ;
        }
        System.out.print(x);
        print(x+1,n);
    }
}
