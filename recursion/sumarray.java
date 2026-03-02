package recursion;

public class sumarray {
        public static void main(String args[]){
            int a[]={2,3,4,6};
            int index =0;
            System.out.print(array(a,index));


        }
        public static int  array(int a[],int index){
            if(a.length==index){
                return 0 ;
            }
            int sum =0;
            sum = sum +a[index];
           sum = sum + array(a,index +1);
                return sum;
        }
}
