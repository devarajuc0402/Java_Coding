package Thread;

public class CreateThread extends Thread {

	@Override
	public void run() {
		
		System.out.println(
	            "Thread: " +
	            Thread.currentThread().getName()
	        );
	}
	
	public static void main(String[] args) {
		
		CreateThread thread = new CreateThread();
		
		thread.start();
	}
}
