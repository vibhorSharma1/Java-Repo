import java.util.Scanner;
public class CaesarCipher {
    public static String caesarCipher(String s, int k){
        if(s.length()==0){
           return "";
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(Character.isLetter(s.charAt(i))){
                int a=((int)s.charAt(i)+k);
                // if(s.charAt(i)=='z' ){
                //    a=97-(int)s.charAt(i);
                // }
                // if(s.charAt(i)=='Z' ){
                //     a=64-(int)s.charAt(i);
                //  }
                sb.append((char)a );
            }else{
                sb.append(s.charAt(i));
            }
        }
        String result= new String(sb);
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s=sc.nextLine();
        int n=sc.nextInt();
        System.out.println(caesarCipher(s,n));
    }
}
