import java.lang.reflect.Field;

public class Demo{
   
    public static void main(String[] args)  {
        InnerDemo innerDemo = new InnerDemo();
        // System.out.println(innerDemo.value);
        try{
            Class<?> a=Class.forName("InnerDemo");
        Field f=a.getDeclaredField("value");
        f.setAccessible(true);
        InnerDemo i=(InnerDemo) a.newInstance();
        // f.set(i,10);
        System.out.println("Value set to: " + f.get(i));
        }catch(Exception e){
            e.printStackTrace();
        }

    }
}

class InnerDemo {
   private int value=100;
    
}