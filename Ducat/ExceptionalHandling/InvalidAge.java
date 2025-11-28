
class InvalidAgeException extends Exception{
    String message;
    public InvalidAgeException(){
        this.message="Invalid Age Exception";
    }
    public InvalidAgeException(String agr){
        super(agr);
    }

}

public class InvalidAge {
    public static void main(String[] args) {
        // if (args.length==0) {
        //     System.out.println("Please provide age");
        //     return;
            
        // }
        // else{
        //     try {
        //         int a=Integer.parseInt(args[0]);
        //         if (a<18) {
        //             throw new InvalidAgeException("Age must be greater than 18");
        //         } else {
        //             System.out.println("Welcome to vote");
        //         }
        //     } catch (Exception e) {

                
        //         // TODO: handle exception
        //         System.out.println(e.getMessage());
        //     }

            double a=10.0/0.0;
            System.out.println(a);
        
    }
}
