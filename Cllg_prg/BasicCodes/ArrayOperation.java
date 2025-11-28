import java.util.Scanner;
import java.io.*;

public class ArrayOperation {
    static Scanner sc=new Scanner(System.in);
    static void insertion(int arr[],int i){
        if (i >= arr.length) {
            System.out.println("Array is full!");
            return;
        }
        System.out.println("Enter the element to be inserted");
        int a=sc.nextInt();
        arr[i]=a;
        
        // Write to file after insertion
        try (FileWriter writer = new FileWriter("result.txt")) {
            for (int j = 0; j <= i; j++) {
                writer.write(arr[j] + " ");
            }
            System.out.println("Element inserted successfully and written to file");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    static void deletion(int arr[]){
        System.out.println("Enter the element to be deleted");
        int a=sc.nextInt();
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==a){
                for (int j = i; j < arr.length - 1; j++) {
                    arr[j] = arr[j + 1];
                }
                arr[arr.length - 1] = 0;
                found = true;
                break;
            }
        }
        if (found) {
            System.out.println("Element deleted successfully");
        } else {
            System.out.println("Element not found");
        }
        
        // Write updated array to file
        try (FileWriter writer = new FileWriter("result.txt")) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != 0) {
                    writer.write(arr[i] + " ");
                }
            }
            System.out.println("Array updated in file after deletion");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    static void search(int arr[]){
        System.out.println("Enter the element to be searched");
        int a=sc.nextInt();
        boolean found = false;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==a){
                System.out.println("Element found at index "+i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Element not found");
        }
    }
    static void update(int arr[]){
        System.out.println("Enter the index to update");
        int index = sc.nextInt();
        if (index < 0 || index >= arr.length) {
            System.out.println("Invalid index!");
            return;
        }
        System.out.println("Enter the new element");
        int newValue = sc.nextInt();
        arr[index] = newValue;
        
        // Write updated array to file
        try (FileWriter writer = new FileWriter("result.txt")) {
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] != 0) {
                    writer.write(arr[i] + " ");
                }
            }
            System.out.println("Array updated in file after modification");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
    static void display(int arr[], int j) {
        try {
            // Read from file and display on console
            BufferedReader reader = new BufferedReader(new FileReader("result.txt"));
            String line = reader.readLine();
            System.out.println("Array from file:");
            System.out.println(line);
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading from file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
         int i=0;
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        
        while (true) {
            System.out.println("\nSelect the operation");
            System.out.println("1.Insertion");
            System.out.println("2.Deletion");
            System.out.println("3.Search");
            System.out.println("4.Update");
            System.out.println("5.Display");
            System.out.println("6.Exit");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    insertion(arr,i);
                    i++;
                    break;
                case 2:
                    deletion(arr);
                    break;
                case 3:
                    search(arr);
                    break;
                case 4:
                    update(arr);
                    break;
                case 5:
                    display(arr,i);
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
