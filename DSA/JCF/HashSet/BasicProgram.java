package HashSet;

import java.util.HashSet;

public class BasicProgram {
    public static void main(String[] args) {
        HashSet<Integer> hasSet=new HashSet<>();
        int element=10;
        System.out.println(hasSet.contains(element) ? "Exits" : "Not");
    }
}
