package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class ArrayListEx {
    public static void main(String[] args) {
        ArrayList<Integer> list=new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);
        list.add(20);
        list.add(10);
        list.add(20);
        list.add(70);
        // System.out.println(list.lastIndexOf(20));
        // System.out.println(list.contains(10));
        for (int var : list) {
            System.out.println(var);
        }
        Iterator i=list.iterator();
        System.out.println(i+"value of i");
        System.out.println(i.next()+"value of i.next()");
        while(i.hasNext()){
            System.out.println(i.next());
        }
        System.out.println(i.next()+"value of i.next() after while loop" );
    }
}
