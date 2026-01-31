package multithreading;


class Mythread extends Thread {
	public void run() {
		for (int i = 0; i <= 5; i++) {
			System.out.println(Thread.currentThread().getName() + ":" + i);
			Thread.yield();//pause hint
		}
	}
}

public class Fifth {

	public static void main(String[] args) {
		System.out.println("main thread started");
		Mythread t1=new Mythread();
		Mythread t2=new Mythread();
		
		t1.setName("thread 1");
		t2.setName("thread 2");
		
		t1.start();
		t2.start();

	}

}
