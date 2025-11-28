import java.util.Arrays;

public class leet {


    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
          return false;
        }
        StringBuilder sb1 = new StringBuilder(t);
        for (int i = 0; i < s.length(); i++) {
          for (int j = 0; j < sb1.length(); j++) {
            if (s.charAt(i) == sb1.charAt(j)) {
              sb1.deleteCharAt(j);
            }
          }
        }
    
        if (sb1.length() == 0) {
          return true;
        }
        return false;
    
      }
    
    public static void main(String[] args) {
        String a="EARTH";
        String b="HEART";
        char[] str1=a.toCharArray();
        char[] str2=b.toCharArray();  
        Arrays.sort(str1);
        Arrays.sort(str2);
        if ((new String(str1)).equals(new String(str2))){
             System.out.println("Anagrams");
        }else{
            System.out.println("Not Anagrams");
        }

    }
}
