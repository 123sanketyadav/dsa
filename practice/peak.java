package practice;

public class peak {
    public static void main(String args[]){
        int a[]={0,2,1,0};
        peak2(a);

      
    }
    public static void peak1(int a[]){
          int max = Integer.MIN_VALUE;
        int index=0;
        for(int i =0; i<a.length;i++){
            if(a[i]>max){
                index=i;
                max=a[i];
            }
        }
        System.out.print(index);

    }
    public static void peak2(int a[]){
        int l =0;
        int h=a.length-1;
        while(l<h){
            int mid = (l+h)/2;
            if(a[mid]<a[mid+1]){
                l = mid+1;
            }
            else{
                h=mid;
            }
           
        }
         System.out.print(l);
    }
}
