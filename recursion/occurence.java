package recursion;

public class occurence {
    public static void  main(String args[]){
        int a[]={8,3,6,9,5,10,2,5,3};
        int key = 5;
        int i =0;
              System.out.print(occur(a,key,i));
    }
    static int occur(int a[],int key, int i){
        if(a.length== i){
            return -1;
        }
        if(a[i]==key){
            return i;
        }
        return occur(a,key,i+1);
    }
    
}
