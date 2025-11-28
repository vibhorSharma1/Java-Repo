// *****
// *   *
// *   *
// *   *
// *****
public class pattern2 {
    //i used for  and j used for stars
    static void squarePattern(int i,int j){
        if(i<=0){
            return;
        }
        if(i==1 || i==j){
           starLine(j);
        }else{
            star(j,j);
        }
        System.out.println();
        squarePattern(--i,j);
    }
    static void starLine(int i){
        if(i<=0){
            return;
        }
        System.out.print("*");
        starLine(--i);
    }
    static void star(int j,int c){
        if(c<=0){
            return;
        }
        if(c==1 || c==j){
            System.out.print("*");
        }else{
            System.out.print(" ");
        }
        star(j, --c);
    }
    public static void main(String[] args) {
        squarePattern(5, 5);
    }
}
