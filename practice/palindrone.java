package practice;

public class palindrone {
    public static void main(String args[]){
        int a[] ={1,2,1,4};
        int l =0;
        int h = a.length-1;
        boolean b = true;
        while(l<=h){
            if(a[l]!=a[h]){
                b=false;
            }
            l++;
            h--;
        }
        System.out.print(b);
    }
    

}
