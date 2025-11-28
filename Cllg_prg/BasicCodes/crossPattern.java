public class crossPattern {
    static void print(int i,int line){
       if(i<=0){
        return ;
       }
       print(--i,line);
       pr(i,line,line);
       System.out.println();
    }
    static void pr(int i,int line,int star){
        if(line<=0){
            return;
        }
        pr(i,--line,star);
        if(line==i || line==star-i){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }
    }
    public static void main(String[] args) {
        print(21, 21);
    }
}
