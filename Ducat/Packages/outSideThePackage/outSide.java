package outSideThePackage;
import withInPackage.withIn;

public class outSide {
    void display(){
        System.out.println("Out Side Display Called");
    }
    public static void main(String[] args) {
        outSide obj = new outSide();
        obj.display();

        withIn obj2 = new withIn();
        obj2.show();
    }
}
