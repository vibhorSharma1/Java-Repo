import java.io.*;
import java.util.*;

public class ques8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();  // Consume the leftover newline after reading the number
        
        List<String> input = new ArrayList<>();
        for(int i = 0; i < n; i++){
            String line = sc.nextLine();
            input.add(line);
        }

        for(String l : input){
            Set<String> arr = new LinkedHashSet<>(Arrays.asList(l.split(" ")));
            for(String str : arr){
                System.out.print(str + " ");  // Print with a space
            }
            System.out.println();  // Print a new line after each processed line
        }
    }
}

