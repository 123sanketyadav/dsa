package recursion;

public class globalvariable {
    static int  x = 10;
    public static void main(String args[]){
        fun();
        System.out.println(x);
    }
    static void fun(){
        x = 101;
        
    }
}
