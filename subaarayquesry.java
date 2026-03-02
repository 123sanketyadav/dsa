public class subaarayquesry {
    public static void main(String args[]){
        fo1(6,4);
        whil(6,4);
       // recur(6,4);
    }

    static void fo1(int m , int n){
        int a = 6;
        int b = 4;
        int sum =0;
        for(int i =0 ;i<a;i++){
            sum = sum + b;
        }
        System.out.println(sum);

    }
    static void whil(int m ,int n){
        int sum =0;
        int i =0;
        while(i<n){
            sum = sum +m;
            i++;
        }
        System.out.println(sum);
    }
    static void recur(int a ,int b){
        if(b ==0){
            return;
        }
     //   System.out.println(sum);
    }
}

