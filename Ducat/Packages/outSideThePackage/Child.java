package outSideThePackage;
import withInPackage.Base;
public class Child extends Base {
    public static void main(String[] args) {
        Child obj = new Child();
        obj.basemethod();
    }
    
}
