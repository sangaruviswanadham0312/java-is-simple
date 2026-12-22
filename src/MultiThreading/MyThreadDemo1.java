package MultiThreading;

public class MyThreadDemo1 extends Thread {

	public static void main(String[] args) {
		System.out.println("main method started ");
		Thread.currentThread().setPriority(5);
		MyThreadDemo1 m = new MyThreadDemo1();
		m.setDaemon(true);
		m.start();
		for (int i = 0; i <= 100; i++) {
			System.out.println("main " + i);
		}
		System.out.println("main method ended ");
	}
	@Override
	public void run() {
		Thread.currentThread().setPriority(MAX_PRIORITY);
		Thread.currentThread().setName("Vcube-1");
		System.out.println(Thread.currentThread());
		for (int i = 0; i <= 100; i++) {
			System.out.println("run " + i);
		}
	}

}
