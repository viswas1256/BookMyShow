package multithreading;


class Thread1 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("thread 1 info :"+i);
		}
	}
	
}
class Thread2 extends Thread{
	@Override
	public void run() {
		currentThread().setPriority(MAX_PRIORITY);
		for(int i=0;i<=10;i++) {
			System.out.println("thread 2 info :"+i);
		}
	}
	
}
class Thread3 extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("thread 3 info :"+i);
		}
	}
	
}

public class Fourth {

	public static void main(String[] args) {
		System.out.println(Thread.currentThread());
		Thread1 t1=new Thread1();
		Thread2 t2=new Thread2();
		Thread3 t3 =new Thread3();
		t1.start();
		t2.start();
		t3.start();
		
		}

}
