public class prg2 {
    public static void main(String[] args) {
        long start,end;
        String a="Vibhor";
        start=System.nanoTime();
        for(int i = 0;i<50;i++){
            System.out.println(a);
        }
        end=System.nanoTime();
        System.out.println(end-start);
        StringBuffer b=new StringBuffer("Vibhor");//15374400
        start=System.nanoTime();
        for(int i = 0;i<50;i++){
            System.out.println(b);
        }
        end=System.nanoTime();
        System.out.println(end-start);//11268300
        StringBuilder c=new StringBuilder("Vibhor");
        start=System.nanoTime();
        for(int i = 0;i<50;i++){
            System.out.println(c);
        }
        end=System.nanoTime();
        System.out.println(end-start);//13057200
    
    }
}
