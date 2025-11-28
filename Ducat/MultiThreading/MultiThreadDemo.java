package MultiThreading;


class MyThread1 implements Runnable{
    public void run(){
        System.out.println(Thread.currentThread().getName());
    }
}
public class MultiThreadDemo {
    public static void main(String[] args) {
        Thread t1=new Thread(new MyThread1());
        t1.run();
        t1.run();
        t1.start();
    }
}
