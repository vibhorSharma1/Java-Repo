import java.util.*;

class TwoStack{
    int arr[]=new int[10];
    int top1=-1,top2=arr.length;
    void push1(int x){
        if(top1<top2-1){
            top1=top1+1;
            arr[top1]=x;
        }else{
            System.out.println("Stack1 overflow");
        }
    }
    void push2(int x){
        if(top1<top2-1){
            top2=top2-1;
            arr[top2]=x;
        }else{
            System.out.println("Stack2 overflow");
        }
    }
    void pop1(){
        if(top1>=0){
            System.out.println(arr[top1]);
            top1=top1-1;
        }else{
            System.out.println("Stack1 underflow");
        }
    }
    void pop2(){
        if(top2<arr.length){
            System.out.println(arr[top2]);
            top2=top2+1;
        }else{
            System.out.println("Stack2 underflow");
        }
    }
    void displayArray(){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}

public class TwoStackInOneArray {
    public static void main(String[] args) {
        TwoStack s=new TwoStack();
        int index1=1;
        int index2=1;
        Scanner sc=new Scanner(System.in);
        Stack s1=new Stack();
        Stack s2=new Stack();
        s1.push(1);
        s1.push(2);
        s1.push(3);
        s1.push(4);
        s1.push(5);
        s2.push(6);
        s2.push(7);
        s2.push(8);
        s2.push(9);
        s2.push(10);
        while(true){
            System.out.println("Enter the Choice:");
            System.out.println("\n1.Insert from Stack1 \n2.Insert from Stack2 \n3.Delete the Value of Stack1 from the array" +
                    "\n4.Delete the value of Stack2 from the Array \n5.Display the Array \n6.Exit");
            int ch=sc.nextInt();
            switch (ch){
                case 1:{
                    s.push1((int)s1.get(index1));
                    index1++;
                    break;
                }
                case 2:{
                    s.push2((int)s2.get(index2));
                    index2++;
                    break;
                }
                case 3:{
                    s.pop1();
                    index1--;
                    break;
                }
                case 4:{
                    s.pop2();
                    index2--;
                    break;
                }
                case 5:{
                    s.displayArray();
                    break;
                }
                case 6:{
                    return;
                }
                default:{
                    System.out.println("Enter a valid choise");
                    break;
                }
            }
        }
    }
}
