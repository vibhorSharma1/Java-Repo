public class DigitSum {
    static int  sumOfEven(int n){
        if(n<=0 ) return 0;
        if(n%2==0) return n%10 + sumOfEven(n/10);
        else return sumOfEven(n/10);
    }
   static int sumOfPrime(int n){
        if(n<=0 ) return 0;
        if(isPrime(n%10)) return n%10 + sumOfPrime(n/10);
        else return sumOfPrime(n/10);
    }
    static boolean isPrime(int n) {
        if(n==2|| n==3 || n==5 || n==7) return true;
        else return false;
    }
    static int maxNumber(int n,int max){
        if(n>0){
            if(n%10>max){
                max=n%10;
            }
            maxNumber(n/10,max);
        }
        return max;
    }
    static int factorial(int n){
        if(n==0 || n==1) return 1;
        return n*factorial(n-1);
    }
    static int fibonocci(int n){
        if(n<=1)return 0;
        if(n==2) return 1;
        return fibonocci(n-1) + fibonocci(n-2);
    }
    static void printArray(int[] arr,int i){
        if(i>arr.length)return;
        System.out.print(arr[i]+"->");
        printArray(arr,i+1);
    }
    static int sumArray(int[] arr,int i){
        if(i>arr.length)return 0;
        return arr[i] + sumArray(arr,i+1);
    }
    static int maxArray(int[] arr,int i,int max){
        if(i>arr.length)return 0;
        if(arr[i]>max) max=arr[i];
        return maxArray(arr,i+1,max);
    }
    static boolean isSortedArray(int[] arr,int i){
        if(i>arr.length -1)return true;
        if(arr[i-1]>arr[i]) return false;
        return isSortedArray(arr,i+1);
    }

    void sum(int x,int y){
        System.out.println(x+y);
    }

    void sum(int x,int y,int z){
        System.out.println(x+y+z);
    }

    public static void main(String []args){
        System.out.println(sumOfEven(124856));
        System.out.println(sumOfPrime(1245));
        System.out.println(factorial(5));
        System.out.println(fibonocci(5));
        System.out.println(maxNumber(1245,0));
    }
}
