package practice;

public class swap {
        public static void main(String args[]){
            int a[]={2,7,11,15,4};
            int l =0 ; 
            int h= a.length-1;
            while(l<h){
                int temp = a[l];
                a[l] = a[h];
                    a[h] = temp;
                    l++;
                    h--;
                
            }
            for(int i =0; i<a.length;i++){
                System.out.print(a[i]+" ");
            }

        }
}
