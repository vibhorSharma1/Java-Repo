// *****
// *****
// *****
// *****
// *****
public class pattern1 {
    //i used for lines and j used for stars
     static void squarePattern(int i,int j){
        if(i<=0){
            return;
        }
        starLine(j);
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
    public static void main(String[] args) {
        // squarePattern(5, 5);
    }
}
