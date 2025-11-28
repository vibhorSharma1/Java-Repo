import java.util.Scanner;

public class ProperCase {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);  // Create a new scanner object and assign it to the variable 'sc'. The variable 'sc' is used to read user input from the keyboard.
        String str=sc.nextLine();
        str=str.toLowerCase();
        StringBuilder sb =new StringBuilder();
        sb.append((str.charAt(0)+"").toUpperCase());
        System.out.println(sb);
        for(int i=1;i<str.toCharArray().length;i++){
            if(Character.isWhitespace(str.charAt(i))){
                //    sb.append("");
                   sb.append((str.charAt(i)+"").toUpperCase());
            }else{
                sb.append(str.charAt(i));
            }
        }
        System.out.println(sb);
        sc.close();  // Close the scanner object 'sc'.
}
}

