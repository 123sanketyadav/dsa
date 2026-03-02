package practice;

public class missingnumber {
        public static void main(String args[]){
            int a[]={3,0,1};
            System.out.print(rev(a));
            
        }
        public static int rev(int a[]){
            int n = a.length;
            int m = n*(n+1)/2;
            int sum =0;
            for(int i =0 ; i<n;i++){
                sum = sum +a[i];
            }
            System.out.println(m);
            System.out.println(sum);
            return m-sum;
        }
}
