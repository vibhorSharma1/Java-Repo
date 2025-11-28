import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.*;
public class prg1 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the String:");
        String a= sc.nextLine();
        // int n=a.length()/2;
        // for(int i=0;i<n;i++){
        //     if(a.charAt(i)!=a.charAt(a.length()-1-i)){
        //         System.out.println("Not a palindrome");
        //         return;
        //     }
        // }
        int i=0;
        int j=a.length()-1;
        while(i<=j){
            if(a.charAt(i)!=a.charAt(j)) {
                System.out.println("Not a palindrome");
                return;
            }
            i++;
            j--;
        }
        System.out.println("Palindrome");
        System.setOut(null);



        PrintStream out=new PrintStream("V:\\Programs\\JAVA\\Cllg_prg\\info2.pdf");
        out.println("hello");

        }
    }

