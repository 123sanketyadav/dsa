package recursion;

public class arrayprint {
        public static void main(String args[]){
            int a[]={2,3,4,5,6};
            int n = a.length;
            int index=0;
            array(a,index);
        }
        public static void array(int a[],int index ){
            if(a.length == index){
                return;
            }
            
            array(a, index +1 );System.out.print(a[index]);
            

        }
}
