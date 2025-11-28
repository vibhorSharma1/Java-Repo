package MultiThreading;

public class MultiThreadingFirstPrg extends Thread {
    public void run(){
        for(int i=1;i<=5;i++){
            System.out.println("Child Thread is running..."+ this.getName());
        }
    }
    public static void main(String[] args) {
        MultiThreadingFirstPrg t1=new MultiThreadingFirstPrg();//New Born Stage
        MultiThreadingFirstPrg t2=new MultiThreadingFirstPrg();//New Born Stage
        MultiThreadingFirstPrg t3=new MultiThreadingFirstPrg();//New Born Stage
        // t1.setPriority(6);
        t1.start();
        t2.start();
        t3.start();
        

    }
}
/*
 * class myThread extends Thread{
 * public void run(){
 *      //body
 *        ....//Running stage
 * 
 *       ==== sleep(1000),wait() waiting stage/blockpool stage
 *       dead()//kill stage
 * }
 *   if all processer cycle are completed i.e dead stage
 * }
 * mythread t1=new mythread();//New Born Stage
 * t1.start();//Runnable Stage
 */