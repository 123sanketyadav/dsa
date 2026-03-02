package recursion;

public class twosumleet {
    public static void main(String args[]){
        int a[]={2,7,11,15};
        int target = 9;
        int l =1;
        int r =a.length;
        
        while(l<r){
            int t= a[l]+a[r];
            if(t==target){
                System.out.print(l+" "+r);
            }
            if(t<target){
                l++;
            }
            else{
                r--;
            }
        }

    }
    
}
