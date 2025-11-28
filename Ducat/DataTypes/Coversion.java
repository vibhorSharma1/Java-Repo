package DataTypes;



public class Coversion {
    public static void main(String[] args) {
        byte b=(byte)128;
        int i=21;
        System.out.println(b);//-128
        // In this situation, JRE converts 1's complement and 2's complement and soon .
        int a=(byte)2 + 64 + (char)12 + (short)128;
        System.out.println(a);
        // System.out.println(type(i));
    }
}

