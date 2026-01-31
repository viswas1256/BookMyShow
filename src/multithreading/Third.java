package multithreading;

import java.util.Timer;

class AudioThread extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("audio info");
		}
	}
	
}
class VideoThread extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("video info");
		}
	}
	
}
class TimerThread extends Thread{
	@Override
	public void run() {
		for(int i=0;i<=10;i++) {
			System.out.println("timer info");
		}
	}}
public class Third {

	public static void main(String[] args) {
		System.out.println("main method started");
		AudioThread a=new AudioThread();
		VideoThread v=new VideoThread();
		TimerThread t=new TimerThread();
		a.start();
		v.start();
		t.start();

	}

}
