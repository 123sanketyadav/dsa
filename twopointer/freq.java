package twopointer;

public class freq {
    public static void main(String args[]){
        int a []= {1,2,1,3,2,1,4};
        int n = a.length;
        for(int i =0 ; i<n ;i++){
            if(a[i]==-1){
                continue;
            }
            int b = a[i];
            int count =0;
            for(int j =i ; j<n ; j++){
                if(b==a[j]){
                    count++;
                    a[j]=-1;
                }

            }
           System.out.println(b + " -> " + count);
        }
    }
    
}
