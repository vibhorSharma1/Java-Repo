class Test extends Exception{
   public Test(String mgs){
    super(mgs);
   }
}

class Demo{
    public void risk()throws Test{
        throw new Test("This is a custom exception");
    }
}

public class CheckedException {
    public static void main(String[] args) {
        Demo d=new Demo();
        try {
            d.risk();
        } catch (Throwable e) {
            // TODO: handle exception
        }

    
    }
}
