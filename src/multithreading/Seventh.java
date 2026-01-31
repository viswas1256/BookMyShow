package multithreading;

public class Seventh extends Thread    {
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("child : "+i);
		}
	}
	public static void main(String[] args) throws InterruptedException {
		System.out.println("main method started");
		
		Seventh s=new Seventh();
		s.start();
		
		for(int i=0;i<=10;i++) {
			Thread.sleep(500);
			System.out.println("main : "+i);
		}
		System.out.println("main method ended  ");
	}

}
