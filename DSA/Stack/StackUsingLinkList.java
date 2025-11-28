import java.util.*;

class Node<T>{
    T number;
    Node<T> next;

    Node(T val){
        this.number=val;
        this.next=null;
    }
}
class DemoStack<T>{
    Node<T> top=null;

    public void push(T number){
        Node<T> node=new Node<>(number);
        if(top==null){
            node.next=top;
            this.top=node;
        }else{
            
        }
    }
    public T pop(){
        if(top==null){
            System.out.println("Stack is Empty");
            return null;
        }else{
            Node<T> node=top;
            top=null;
            return node.number;
        }
    }
    public T peek(){
        if(top==null){
            System.out.println("Stack is Empty");
            return null;
        }
        else{
            Node<T> node=top;
            return node.number;
        }
    }
    public void display(){
        Node temp=top;
        while (temp!=null){
            System.out.print(temp.number+"->");
            temp=temp.next;
        }
    }
    boolean isEmpty(){
        if(top==null){
            return true;
        }
        return false;
    }

    public int search(T number){
        Node temp=top;
        int count=1;
        if(temp==null){
            System.out.println("Stack is Empty");
            return -1;
        }
        while(temp!=null){
            if(temp.number==number){
                return count;
            }
            count++;
            temp=temp.next;
        }
        return -1;
    }
    public String toString(){
        Node temp=top;
        String result="[";
        while (temp!=null){
            result+=(temp.number +",");
            temp=temp.next;
        }
        return result+"]";
    }
}

public class StackUsingLinkList {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        DemoStack demoStack=new DemoStack();
        while(true){
        System.out.println("1.Push \n2.Pop \n3.Peek \n4.Display \n5.Exit");
        System.out.println("\n Enter Your Choice: ");
        int choice=sc.nextInt();
        switch (choice){
            case 1: {
                int number = sc.nextInt();
                demoStack.push(number);
                break;
            }
            case 2:{
                Object number=demoStack.pop();
                System.out.println("Poped Element "+number);
                break;
            }
            case 3:{
                System.out.println("Peek Element is "+demoStack.peek());
                break;
            }
            case 4:{
                demoStack.display();
                System.out.println(demoStack);
                break;
            }
            case 5:{
                return;
            }
            default:{
                System.out.println("Enter a valid Choice");
            }

        }

        }
    }
}
