package Array;

import java.util.Scanner;

public class SecondLargestNumber {
    static int findSecondLargest(int[] arr) {
        int firstLargest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for (int num : arr) {
            if (num > firstLargest) {
                secondLargest = firstLargest;
                firstLargest = num;
            } else if (num > secondLargest && num != firstLargest) {
                secondLargest = num;
            }
        }

        return secondLargest;
    }

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size=sc.nextInt();
        int arr[]=new int[size];
        System.out.println("Enter the elements of array");
        for(int i=0;i<size;i++) {
        	arr[i]=sc.nextInt();
        }
        int secondLargest=findSecondLargest(arr);
        System.out.println("The second largest number is: " + secondLargest);
    }
}
