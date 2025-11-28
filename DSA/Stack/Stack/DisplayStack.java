package Stack;

import java.util.*;

class PrintStack{
    public void show(){
        Stack stack=new Stack();
        stack.push(12);
        stack.push(17);
        stack.push(16);
        stack.push(15);
        stack.push(14);
        stack.push(13);
        System.out.println(stack);
        System.out.println("Using Loop");
        for(int i=0;i<stack.size();i++) {
            System.out.print(stack.get(i) + "->");
        }
        System.out.println();
        System.out.println("Reverse Using Loop");
        for(int i=stack.size()-1;i>=0;i--){
            System.out.print(stack.get(i) + "->");
        }
    }
}
public class DisplayStack {
    public static void main(String [] agrs){
        PrintStack p=new PrintStack();
        p.show();
    }
}
