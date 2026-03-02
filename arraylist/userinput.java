package arraylist;
import java.util.*;

public class userinput {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
            ArrayList<Integer> l= new ArrayList<>();
            int n = sc.nextInt();
            for(int i =0 ; i<n;i++){
            l.add(sc.nextInt());
            }
            System.out.print(l);
            int max =Integer.MIN_VALUE;
            for(int i =0;i<l.size();i++){
                if(l.get(i)>max){
                    max=l.get(i);
                }
            }
            System.out.println(max);
    }
}
