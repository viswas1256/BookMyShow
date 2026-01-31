package multithreading;

public class Second extends Thread{

	public static void main(String[] args) {
		System.out.println("main method started");
		System.out.println(Thread.currentThread());
		Second s=new Second();
		Thread t =new Thread();
		s.start();
		for(int i=0;i<=20;i++) {
			System.out.println("main method");
		}
		
		System.out.println("main method ended");
	}
	@Override
	public void run() {
		System.out.println("show method called");
		System.out.println(Thread.currentThread());
		for(int i=0;i<=20;i++) {
			System.out.println("show method");
		}
		System.out.println("show method ended");
	}

}
