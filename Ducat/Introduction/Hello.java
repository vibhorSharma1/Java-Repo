import java.io.PrintStream;

class Hello{
 public static void main(String []args){
	//PrintStream hi=System.out;
	PrintStream hi=new PrintStream(System.out);
	
	// PrintStream hi=new PrintStream(sy.out);
	hi.print("Hello World");

	for(int i=0;i<args.length;i++){
		System.out.println(args[i]);
}
	
	  Hello h= new Hello();
      h.main(15);
	  String arr[]={"hello","ram"};
	  h.main(arr);
}
	public  void main(int a){
	System.out.println(a);

}
}

// IN the Scenario of two main method in a same class , the main method is the overloaded method.
// The overloaded method in a class has multiple method have same name but diff signature that conscept is know as method overLoading.  