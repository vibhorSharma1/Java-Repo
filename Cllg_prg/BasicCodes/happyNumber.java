import java.util.Scanner;

public class happyNumber {
  static int count(int n) {
    int c = 0;
    while (n > 0) {
      c++;
      n /= 10;
    }
    return c;
  }

  static boolean isHappy(int n) {
    int a = n;
    int b = n;
    while (true) {
      a = slow(a);
      b = fast(b);
      if (b == 1) {
        return true;
      }
      if (a == b) {
        return false;
      }
    }
  }

  static int square(int n) {
    int sum = 0;
    while (n > 0) {
      sum += ((n % 10) * (n % 10));
      n = n / 10;
    }
    return sum;
  }

  static int slow(int n) {
    return square(n);
  }

  static int fast(int n) {
    int a = square(n);
    return square(a);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter a number: ");
    int n = sc.nextInt();
    if (isHappy(n)) {
      System.out.println("It is happy Number");
    } else {
      System.out.println("It is not Happy Number");
    }
  }
}
