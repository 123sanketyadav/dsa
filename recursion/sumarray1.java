package recursion;

public class sumarray1 {
    public static void main(String args[]){
        int a[]={1,3,4,9};
        int l = 0;
        int r = a.length-1;
        int target=10;
        while(l<r){
            if(a[l]+a[r]==target){
                System.out.print(l+" "+r);
            }
            if(a[l]+a[r]<target){
                 l=l+1;
            }
            else{
                r--;
            }
        }

    }
    
}
