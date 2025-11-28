import java.io.*;
import java.util.*;

public class ques5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        // Take the number of inputs
        int n = sc.nextInt();
        sc.nextLine();  // Consume the leftover newline
        
        // Array to store the input strings
        String arr[] = new String[n];
        
        // Reading the input numbers as strings
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextLine();
        }
        
        // Checking the range for each number
        for (int i = 0; i < n; i++) {
            try {
                // Parsing the input as a long value
                long number = Long.parseLong(arr[i]);
                
                System.out.println(arr[i] + " can be fitted in:");
                
                // Check if the number fits into a byte
                if (number >= Byte.MIN_VALUE && number <= Byte.MAX_VALUE) {
                    System.out.println("* byte");
                }
                
                // Check if the number fits into a short
                if (number >= Short.MIN_VALUE && number <= Short.MAX_VALUE) {
                    System.out.println("* short");
                }
                
                // Check if the number fits into an int
                if (number >= Integer.MIN_VALUE && number <= Integer.MAX_VALUE) {
                    System.out.println("* int");
                }
                
                // Long check is not necessary since it's already a long
                System.out.println("* long");
                
            } catch (NumberFormatException e) {
                System.out.println(arr[i] + " can't be fitted anywhere.");
            }
        }
        
        sc.close();
    }
}