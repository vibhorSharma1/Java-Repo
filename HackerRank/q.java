import java.io.*;
import java.util.*;

public class q {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<String> lines = new ArrayList<>();
        
        // Input loop: Read input until 'exit' or end of input
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine();
            if (line.equalsIgnoreCase("exit")) {
                break;
            }
            lines.add(line);
        }
        
        for (String l : lines) {
            StringBuilder sb = new StringBuilder();
            sb.append(l);
            
            if (sb.charAt(0) == 'S') {
                switch (sb.charAt(2)) {
                    case 'M':
                        String s = sb.substring(4, sb.length() - 2);  // Remove "()" from method
                        s = s.replaceAll("([a-z])([A-Z])", "$1 $2");
                        System.out.println(s.toLowerCase());
                        break;
                    case 'V':
                    case 'C':
                        String s1 = sb.substring(4);
                        s1 = s1.replaceAll("([a-z])([A-Z])", "$1 $2");
                        System.out.println(s1.toLowerCase());
                        break;
                }
            } else if (sb.charAt(0) == 'C') {
                switch (sb.charAt(2)) {
                    case 'M':
                        String s = sb.substring(4);
                        String[] words = s.split(" ");
                        StringBuilder result = new StringBuilder(words[0]);
                        for (int i = 1; i < words.length; i++) {
                            result.append(words[i].substring(0, 1).toUpperCase())
                                  .append(words[i].substring(1));
                        }
                        result.append("()");
                        System.out.println(result);
                        break;
                    case 'V':
                        String s1 = sb.substring(4);
                        String[] word = s1.split(" ");
                        StringBuilder result1 = new StringBuilder(word[0]);
                        for (int i = 1; i < word.length; i++) {
                            result1.append(word[i].substring(0, 1).toUpperCase())
                                   .append(word[i].substring(1));
                        }
                        System.out.println(result1);
                        break;
                    case 'C':
                        String s2 = sb.substring(4);
                        String[] word1 = s2.split(" ");
                        StringBuilder result2 = new StringBuilder();
                        for (int i = 0; i < word1.length; i++) {
                            result2.append(word1[i].substring(0, 1).toUpperCase())
                                   .append(word1[i].substring(1));
                        }
                        System.out.println(result2);
                        break;
                }
            }
        }
    }
}