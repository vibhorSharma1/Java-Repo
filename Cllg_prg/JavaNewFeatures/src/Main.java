
class Test{
    int a=10;
}


void main(){
    IO.println("Hello World");
    Test t=new Test();
    System.out.println(t.a);
    ArrayList<Integer> a=new ArrayList<>();
    a.add(10);
    a.add(20);
    a.add(30);
    a.add(40);
    a.add(50);
    IO.println(a);
//    Scanner sc=new Scanner(System.in);
//    IO.print("Send Name");
//    String name=sc.nextLine();
    String name =IO.readln("Enter Name");
    IO.println(name);
}