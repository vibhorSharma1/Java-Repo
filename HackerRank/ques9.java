import java.util.Scanner;

public class ques9 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String str1=sc.nextLine();
        String str2=sc.nextLine();
        System.out.println(str1.length()+str2.length());
        if(str1.compareTo(str2)>0){
            System.out.println("Yes");
        }else{
            System.out.println("No");
        }
        String str3=str1.toUpperCase();
        String str4=str2.toUpperCase();
        str1=str1.replace(str1.charAt(0),str3.charAt(0));
        str2=str2.replace(str2.charAt(0),str4.charAt(0));
        System.out.println(str1+" "+str2);
    }
}
