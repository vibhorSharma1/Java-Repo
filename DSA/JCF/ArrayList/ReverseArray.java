import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Stack;

public class ReverseArray {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList=new ArrayList<>();
        Stack<Integer> stack=new Stack<>();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(3);
        arrayList.add(4);
        arrayList.add(5);


        // Using Colletions.reverce
        // Collections.reverse(arrayList);
        System.out.println(arrayList);

        // using For Loop
        for(int i=arrayList.size()-1;i>=0;i--){
            System.out.print(arrayList.get(i));
        }

        // Using Stack
        for(int i:arrayList){
            stack.push(i);
        }
        System.out.println();
        for(int i=arrayList.size()-1;i>=0;i--){
            System.out.print(stack.get(i));
        }

        

    }
}
