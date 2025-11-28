class Test extends RuntimeException{
    public Test(String agr){
        super(agr);
    }
}

class Demo{
    public void risk() {
        throw new Test("This is an unchecked exception");
    }
}

public class UnCheckException {
    public static void main(String[] args) {
        // Test t=new Test("This is an unchecked exception");
        Demo d=new Demo();
        d.risk();
    }
}
