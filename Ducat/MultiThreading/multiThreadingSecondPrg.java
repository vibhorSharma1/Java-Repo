package MultiThreading;
import MultiThreading.muyThread1;

class myThread extends Thread{
    public void run(){
         for(int i=1;i<=5;i++){
            System.out.println("Child Thread is running..."+ this.getName());
        }
    }
}



public class multiThreadingSecondPrg {
    public static void main(String[] args) {
        myThread m1=new myThread();
        muyThread1 m2=new muyThread1();
        m1.start();
        m2.start();
    }
    
}
