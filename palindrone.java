public class palindrone {
    public static void main(String[] args){
        String str = "absba";
        
;        StringBuilder sb = new StringBuilder(str);
for(int i = str.length() - 1; i >= 0; i--){
    char ch = str.charAt(i);
    sb.append(ch);
    }
   
    

if(sb.equals(rev)){
    System.out.println("palindrone");
}else{
     System.out.println("Not a palindrone");
}
{

        //String str = "abvvsba";
      //  while1(str);

    //     StringBuilder sb = new StringBuilder(str);
    //     sb.reverse();

    //     if (str.equals(sb.toString())) {
    //         System.out.println("Palindrome");
    //     } else {
    //         System.out.println("Not a Palindrome");
    //     }
    // }
}
static void while1(String str){
    int s =0 ;
    int e = str.length() -1;
    while(s<=e){
        if(str.charAt(s) != str.charAt(e)){
            System.out.println("Not a palindrone");
            return;
        }
        s++;
        e--;
    }
    System.out.println("palindrone");
}
}



