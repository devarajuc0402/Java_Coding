package Thread;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;

public class ProducerConsumer {

	public static void main(String[] args) {
		
		BlockingQueue<Integer> bq = new ArrayBlockingQueue<Integer>(3);
		
		Runnable producer = () -> {
			try {
				for(int i=1;i<=5;i++) {
					
					bq.put(i);
					System.out.println("produced: "+i);
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		};
		
		Runnable consumer = () -> {
			try {
				
				for(int i=1;i<=5;i++) {
					int value = bq.take();
					System.out.println("Consumed: "+value);	
				}
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		};
		
		Thread producerThread = new Thread(producer);
		producerThread.start();
		
		Thread consumerThread = new Thread(consumer);
		consumerThread.start();
		
		System.out.println(bq);
	}
}
