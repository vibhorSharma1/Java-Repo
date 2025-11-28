package MultiThreading;

public class muyThread1 extends Thread{
    public void run(){
         for(int i=1;i<=5;i++){
            System.out.println("Child Thread is running..."+ this.getName());
        }
    }
    
}
