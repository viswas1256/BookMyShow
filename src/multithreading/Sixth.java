package multithreading;

class jthread1 extends Thread {
	@Override
	public void run() {
		System.out.println("jthread 1 started");
		int sum = 0;
		for (int i = 0; i <= 50; i++) {
			System.out.println("j1 : " + i);
			sum += i;
		}
		System.out.println("thread 1 ended :" + sum);
	}
}

class jthread2 extends Thread {
	jthread3 j3;

	jthread2(jthread3 j3) {
		this.j3 = j3;

	}

	@Override
	public void run() {
		System.out.println("jthread 2 started");
		int sum = 0;
		for (int i = 50; i <= 100; i++) {
			if (i == 59) {
				try {
				j3.join();
				}catch(InterruptedException e) {
					e.printStackTrace();
				}
			}
			System.out.println("j2 : " + i);
			sum += i;
		}
		System.out.println("thread 2 ended :" + sum);

	}
}

class jthread3 extends Thread {
	@Override
	public void run() {
		System.out.println("jthread 3 started");
		int sum = 0;
		for (int i = 100; i <= 150; i++) {
			System.out.println("j3 : " + i);
			sum += i;
		}
		System.out.println("thread 3 ended :" + sum);

	}
}

public class Sixth {

	public static void main(String[] args) {
		System.out.println("main method started");
		jthread1 j1 = new jthread1();
		jthread3 j3 = new jthread3();
		jthread2 j2 = new jthread2(j3);

		j1.start();
		j2.start();
		j3.start();

	}

}
