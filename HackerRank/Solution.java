import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
        /* Enter your code here. Read input from STDIN. Print output to STDOUT. Your class should be named Solution. */
        Scanner sc=new Scanner(System.in);
        int l=sc.nextInt();
        sc.nextLine();
        String  arr[]=new String[l];
        for(int i=0;i<l;i++){
           arr[i]=sc.nextLine(); 
        }
        for(int i=0;i<l;i++){
            String[]arr1=arr[i].split(" ");
            int a=Integer.valueOf(arr1[0]);
            int b=Integer.valueOf(arr1[1]);
            int n=Integer.valueOf(arr1[2]);
            int sum=(int)(a+Math.pow(2,0)*b);
            System.out.print(sum+" ");
            for(int j=1;j<n;j++){
                sum+=Math.pow(2, j)*b;
                System.out.print(sum+" ");
            }
            System.out.println();
        }
    }
}
