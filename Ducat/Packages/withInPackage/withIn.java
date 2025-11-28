package withInPackage;

public class withIn {
    public void show(){
        System.out.println("With in  Show Called");
    }

    public static void main(String[] args) {
        withIn obj = new withIn();
        obj.show();
    }
}


//Due to this class will be declared as public, the file name should be same as class name.