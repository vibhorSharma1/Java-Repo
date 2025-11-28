package Stack;
import java.util.*;

class StackQueue{
    Stack s1=new Stack();
    Stack s2=new Stack();
    void insertElement(int a){
        s1.push(a);
    }
    void deleteElement(){
        if(s2.isEmpty()){
            if(s1.isEmpty()){
                System.out.println("Queue is Empty");
            }else{
                while(!s1.isEmpty()){
                    s2.push(s1.pop());
                }
                int deletedElement=(int)s2.pop();
                System.out.println(deletedElement+" Delete form Queue");
            }
        }else{
            int deletedElement=(int)s2.pop();
            System.out.println(deletedElement+" Delete form Queue");
        }
    }
    void display(){
        if(s1.isEmpty()){
            if (s2.isEmpty()){
                System.out.println("Queue is Empty");
                return;
            }
        }
        for (int i=s2.size()-1;i>=0;i--){
            System.out.print(s2.get(i)+"->");
        }
        for (int i=0;i<s1.size();i++){
            System.out.print(s1.get(i)+"->");
        }
    }
}

public class QueueUsingStack {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StackQueue stackQueue=new StackQueue();
        while(true){
            System.out.println("Enter your Choice");
            System.out.println("1.Insert \n2.Delete \n3.Display \n4.Exit");
            int choice=sc.nextInt();
            switch (choice){
                case 1:{
                    System.out.println("Enter the number");
                    int number= sc.nextInt();
                    stackQueue.insertElement(number);
                    break;
                }
                case 2:stackQueue.deleteElement();
                    break;
                case 3:stackQueue.display();break;
                case 4:return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
