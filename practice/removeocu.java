package practice;

public class removeocu {
    public static void main(String args[]){
        int a[]={2,3,2,5,6};
        int b[]=new int[a.length];
        int p=0;
            for(int i =0; i<a.length;i++){
                int m=a[i];
                for(int j=0; j<a.length;j++){
                    if(m==a[j]){
                        continue;

                    }
                    else{
                        b[p]=m;
                    }
                }
            }
            for(int i =0; i<b.length;i++){
                System.out.print(b[i]);
            }
    }
}
