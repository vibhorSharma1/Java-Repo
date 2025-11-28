import java.util.*;
public class prg3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String input=sc.nextLine();
        int c=0;
        // String arr[] =input.split(" ");
        // System.out.println(arr.length);
        // for(int i=0;i<input.length()-1;i++){
        //     if(input.charAt(i)==' '){
        //         c++;
        //     }
        // }
        // System.out.println("Total number of words: "+(c+1));
        Scanner sc1=new Scanner(input);
        while(sc1.hasNext()){
            sc1.next();
            c++;
        }
        System.out.println(c);
    }
}
