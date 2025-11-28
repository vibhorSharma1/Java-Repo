package Constructor;

public class Test {
    public static void main(String[] args) {
        String str=null;
        switch (str) {
            case "null":
                System.out.println("null");
                break;
        
            default:
                break;
        }
        System.out.println(str.valueOf(10));
    }
}
