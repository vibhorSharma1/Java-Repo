import java.util.*;
public class rotatePallindron {
    static int count(int n){
       int c=0;
       while(n>0){
        c++;
        n/=10;
       }
       return c;
    }
    static int rotate(int n){
        int x=count(n);
        int a=(int)((n%10)*Math.pow(10, x-1));
        n/=10;
        a+=n;
        return a;
    }
    static boolean pallindron(int n){
        String a=String.valueOf(n).toString();
        int i=0;int j=a.length()-1;
        while(i<=j){
            if(a.charAt(i)!=a.charAt(j)){
                return false;
            }
            i++;j--;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in); 
        System.out.println("Enter the number:" );
        int n=sc.nextInt();
        for(int i=0;i<count(n)-1;i++){
            n=rotate(n);
            if(pallindron(n)){
                System.out.println("The number is  pallindrom after "+ (i+1)+" rotations");
                return;
            }
        }
         System.out.println("The number is not pallindrom");
         int a[]=new int [5];
         List b=Arrays.asList(a);
         b.addFirst(2);
    }
}
