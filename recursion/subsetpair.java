package recursion;

public class subsetpair {
    public static void main(String args[]){
        int a[]={4,5,6};
        for(int i =0; i<a.length;i++){
            for(int j =i+1;j<a.length;j++){
                System.out.print(a[i] +" "+a[j]);
            }
            System.out.println();
        }
    }
}
