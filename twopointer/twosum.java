package twopointer;
public class twosum {

    public static void main(String args[]){
            int a [] = {1,2,3,4,6,8,9};
            int n = a.length;
            int target = 10;
            for(int i =0 ; i<n; i++){
                for(int j = i+1 ; j<n ; j++){
                    int sum = a[i]+ a[j];
                    if(target == sum){
                      System.out.println(i + " " + j);
                    }
                }
            }
    }
    
}
