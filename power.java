public class power {
    public static void main(String[] args) {
        int a =2;
        int b = 5;
        for1(a,b);
        
    }
static void for1(int a ,int b){
    int pow= 1;
    for(int i =1 ;i<=b;i++){
        pow = pow * a;
    }   
    System.out.println(pow);
}
    
    
}
