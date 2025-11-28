public class ReverceInteger {
    public static void main(String[] args) {
        int a=1534236469;
        long result=0;
        while(a>0){
            int b=a%10;
            result=result*10+b;
            System.out.println(result);
            a/=10;
        }
        
    }
}
