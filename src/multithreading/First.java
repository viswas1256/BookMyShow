package multithreading;

public class First {

	public static void main(String[] args) {
		System.out.println("main method started");
		First f=new First();
		f.hello();
		System.out.println("thread info :"+Thread.currentThread());
		System.out.println("main method ended");
	}
	void hello() {
		System.out.println("hello method called");
	}

}
