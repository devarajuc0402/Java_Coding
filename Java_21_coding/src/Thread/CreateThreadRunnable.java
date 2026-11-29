package Thread;

public class CreateThreadRunnable implements Runnable {

	@Override
	public void run() {
		
		System.out.println(
	            "Thread: " +
	            Thread.currentThread().getName()
	        );
	}
	
	public static void main(String[] args) {
		
		Thread thread = new Thread(new CreateThreadRunnable());

        thread.start();
	}
}
