//There is an stack have 5 element WAP to insert an element at the n position from the top.
//WAP to insert an element at the middle of the stack

import  java.util.*;

class Demo{
    void insertAtN(Stack s,int n,int pos){
        if((s.size()+1)==pos){
            s.push(n);
            return;
        }
        int var=(int)s.pop();
        insertAtN(s,n,pos);
        s.push(var);
    }
    void reverseTheStack(Stack s){
        if(s.empty()){
            return;
        }
        reverseTheStack(s);
        int var=(int)s.pop();
        s.push(var);
    }
}

public class InsertAtN {
    public static void main(String[] arg){
        Demo s=new Demo();
        Stack stack=new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        int middle=stack.size()/2;
        s.insertAtN(stack,100,middle);
        System.out.println(stack);
        s.reverseTheStack(stack);
        System.out.println(stack);

    }
}
