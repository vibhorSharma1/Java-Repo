import java.util.*;
class PStack {
    public void check(){
        Stack stack=new Stack();
        String s="Racecar";
        int len=s.length();
        System.out.println(len);
        int p=len/2;
        System.out.println(p);
        for (int i=0;i<p;i++){
            stack.push(s.charAt(i));
        }
        System.out.println(stack);
        for(int i=p+1;i<len;i++){
            if((char)stack.peek()==s.charAt(i)){
                stack.pop();
            }
        }
        System.out.println(stack);
    }
}
public class TStack{
    public static void main(String args[]){
        PStack p=new PStack();
        p.check();
    }
}

