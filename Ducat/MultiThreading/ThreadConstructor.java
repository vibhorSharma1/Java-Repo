package MultiThreading;

class userThread extends Thread{
    public userThread(String name){
        super(name);
    }
    public void run(){
        System.out.println("run method is invoked from" + getName() + "thread");
        for(int i=0;i<5;i++){
            try{
                Thread.sleep(1000);
            }catch(Exception e){
                System.out.println("Exception in userThread");
            }
        }
    }
}

public class ThreadConstructor {
    public static void main(String[] args) {
        Thread t1=Thread.currentThread();
        System.out.println("Main method is invoked by"+t1.getName());
        userThread u1=new userThread("sherrr");
        System.out.println("Invoking Run method");
        u1.start();
        for(int i=0;i<5;i++){
            System.out.println(i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                // TODO: handle exception
            }
        }
        System.out.println("Main is closed");

    }
}
