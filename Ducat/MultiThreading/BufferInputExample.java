package MultiThreading;
import java.io.*;

class myReader{
    BufferedReader b;
    myReader(){
        b=new BufferedReader(new InputStreamReader(System.in));
    }
    public String readData(String mgs){
        try {
            System.out.println(mgs);
            return  b.readLine();
        } catch (Exception e) {
            // TODO: handle exception
            return "Error in I/O";
        }
    }
}

class myName extends Thread{
    myReader r;
    myName(myReader r){
        this.r=r;
    }
    public void run(){
        System.out.println("Name reader start, Reading Name...");
        String name=r.readData("Enter your name: ");
        System.out.println("Your name is "+name);
    }
}

class addressReader extends Thread{
    myReader r;
    addressReader(myReader r){
        this.r=r;
    }
    public void run(){
        System.out.println("Address reader start, Reading Address...");
        String address=r.readData("Enter your address: ");
        System.out.println("Your address is "+address);
    }
}

public class BufferInputExample {
    public static void main(String[] args) {
        myReader r=new myReader();
        myName n=new myName(r);
        addressReader a=new addressReader(r);
        n.start();
        a.start();
    }
}
