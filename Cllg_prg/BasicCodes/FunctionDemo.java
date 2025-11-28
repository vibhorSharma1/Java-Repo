public class FunctionDemo {
   static void sum(){
    System.out.println("This is function 1");
      sum2();  
    }
    static int sum2(){
        System.out.println("This is function 2");
        sum3(0);
       return 0;
    }
    static void sum3(int a){
        System.out.println("This is function 3");
       sum4(9);
    }
    static int  sum4(int a){
        System.out.println("This is function 4");
       return 0;
    }
    public static void main(String[] args) {
        sum();
    }
}
