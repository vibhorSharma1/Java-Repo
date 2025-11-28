import java.util.*;

public class kapsConstant {
  // To remove the digit a from number n
  static int remove(int n,int a){
    int c=0;int d=0;
    while(n>0){
      int x=n%10;
      if(d==0 && x==a){
        n=n/10;d++;
        continue;
      }
      c=c*10+x;n=n/10;
    }
    return reverce(c);
  }
  // To reverce the number
  static int reverce(int n){
    int a=0;
    while(n>0){
      int x=n%10;
      a=a*10+x;
      n=n/10;
    }
    return a;
  }
  // To count the length of number
  static int count(int n) {
    int c = 0;
    while (n > 0) {
      c++;
      n /= 10;
    }
    return c;
  }

  static boolean isKaps(int n) {
    if (n == 6174) {
      return true;
    }
    return false;
  }

  static int sortDiff(int n) {
    int acc=accending(n);
    int dec=reverce(acc);
    if(count(dec)<4){
      dec=dec*10;
    } 
    return dec - acc;
  }
  // To find the minimum digit from the number
  static int ismin(int n){
    Math.min(10,20);
    int min=n%10;
    while(n>0){
      int x=n%10;
      if(x<min){
        min=x;
      }
      n=n/10;
      }
    return min;
  }
  // To arrange the number in accending order
  static int accending(int n){
    int acc=0;
    while(n>0){
      int x=ismin(n);
      n=remove(n, x);
      acc=acc*10+x;
    }
    return acc;
  }
  

  public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter a number:");
    int n=sc.nextInt();
    for(int i=0;i<count(n);i++){
      n=sortDiff(n);
      if(isKaps(n)){
        System.out.println("The number is KapsConstant!");
        return;
      }
    }
    System.out.println("This number isn't KapsConstant!");
  }
}
