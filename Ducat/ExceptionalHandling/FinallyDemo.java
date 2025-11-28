public class FinallyDemo {
    public static void main(String[] args) {
        try{
            int a=10/0;
        }catch(ArithmeticException e){
            e.printStackTrace();
        }finally{
            System.out.println("This block is always executed");
            int a=10/0; // if exception occurs here, it is not handled
        }
    }
}
