public class Demo {
    static{
        Thread t=new Thread();
        System.out.println( t.getPriority());
    }
    public static void main(String[] args) {
        Thread th= new Thread();
       System.out.println( th.getPriority());
    }
}
// We have to add the main method in class for the code execution without the main method the will not able to execute but able to compile 

// In this prg javac src to byte code generated but JRE does not identify in main method show byte code verfication time generate error please define in main method .Due to reason OS does not interact with java prg in run time . JRE is a mediator of OS and Java prg 
