//WAP to insert the element at the bottom of the stack
//WAP to reverse the stack Don't use the extra space and any loop


import java.util.*;

//class IStack{
//    Stack stack=new Stack();
//            Stack reverce=new Stack();
//    void insertAtBottom(int i){
//
//            while(!stack.empty()){
//                int a=(int)stack.peek();
//                reverce.push(a);
//                stack.pop();
//            }
//            stack.push(i);
//            while (!reverce.empty()){
//                int a=(int)reverce.peek();
//                stack.push(a);
//                reverce.pop();
//            }
//
//    }
//    void display(){
//        System.out.println(stack);
//    }
//
//    void insert(int a){
//        stack.push(a);
//    }
//}

class stack{
    void insertAtBottom(Stack s,int a){
        if(s.empty()){
            s.push(a);
            return;
        }
        int var=(int)s.pop();
        insertAtBottom(s,a);
        s.push(var);
    }
    void reverceStack(Stack s){
        if(s.empty()){
            return;
        }
        int var=(int)s.pop();
        reverceStack(s);
        insertAtBottom(s,var);
    }
    boolean isPrime(int n){
        if(n<2){
            return true;
        }
        for(int i=2;i<Math.sqrt(n);i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    int isGreatest(Stack s,int index,int larger){
        if(index>=s.size()){
            return larger;
        }
        if((int)s.get(index)>larger){
            larger=(int)s.get(index);
        }
        isGreatest(s,index+1,larger);
        return larger;
    }

    int sum(Stack s,int sum,int index){
//        if(!s.empty()){
//            int a=(int)s.pop();
//            sum+=a;
//            return sum(s,sum);
//
//        }
//        return sum;
        if(s.size()==index){
            return sum;
        }
        int a=(int)s.get(index);
        if(isPrime(a)){
            sum+=a;
        }
        return sum(s,sum,index+1);
    }
}

public class InsertAtBottom {
    public static void main(String[] arg){
//        IStack stack=new IStack();
//        stack.insert(10);
//        stack.insert(20);
//        stack.insert(30);
//        stack.insert(40);
//        stack.insert(50);
//        stack.display();
//        stack.insertAtBottom(100);
//        stack.display();

        stack s=new stack();
        Stack stack=new Stack();
        stack.push(10);
        stack.push(23);
        stack.push(30);
        stack.push(40);
        stack.push(50);
//        s.insertAtBottom(stack,100);
        System.out.println(stack);
        s.reverceStack(stack);
        System.out.println(stack);
        System.out.println("Sum is "+s.sum(stack,0,0));
        System.out.println(s.isGreatest(stack,0,(int)stack.get(0)));


    }
}
