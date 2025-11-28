public class Recursion {
    static void nu(int n){
        if(n<=0){
            return;
        }
        nu(n-1);
        System.out.println(n);
    }
    public static void main(String[] args) {
        nu(5);
    }
}
