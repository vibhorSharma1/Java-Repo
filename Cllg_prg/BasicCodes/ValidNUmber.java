import java.util.*;
import java.util.regex.*;
public class ValidNUmber {
    public static int countValidWords(String sentence) {
        int v=0;
        sentence=sentence.trim();
        String s=sentence.substring(1,sentence.length()-1);
        String []arr=s.split("\\s+");
        for(String str:arr){
            if(str.isEmpty()){
                continue;
            }
            // System.out.println(str);
            Pattern p = Pattern.compile("^[a-z]+(-[a-z]+)?[!.,]?$");
            Matcher m=p.matcher(str);
            if(m.matches()){
                v++;
            
            }
        }
        return v;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String sentence=sc.nextLine();
        int a=countValidWords(sentence);
        System.out.println(a);
    }
}
