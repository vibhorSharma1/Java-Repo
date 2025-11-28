import java.io.*;
import java.util.*;

public class ques6 {

    public static void main(String[] args)throws Exception {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>0 && b>0 )
        {
            System.out.println(a*b);
        }else{
            throw new Exception("Breadth and height must be positive");
        }
    }
}
