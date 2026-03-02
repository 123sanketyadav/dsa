package recursion;

public class palindrone {
    public static void main(String args[]){

    
     String s[]=   {"a","b","b","a"};
     System.out.print(re(s));
    

}
public static boolean re(String a[]){
     int l =0;
     int r = a.length-1;
     while(l<r){
        if(a[l]!=a[r]){
            return false;
        }
        return true;
     }
     
}
}
