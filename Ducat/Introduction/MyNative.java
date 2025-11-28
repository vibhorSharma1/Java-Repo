public class MyNative {
	public native void sayHello();

	static {
		System.loadLibrary("mynative");
	}

	public static void main(String[] args) {
		new MyNative().sayHello();
	}
}
