package Thread;

import java.util.concurrent.locks.*;

class ReentrantLockCounter {

    private int count = 0;
    
    public static void main(String[] args) {
    	ReentrantLockCounter rc = new ReentrantLockCounter();
    	rc.increment();
    	String res = rc.incrementDisplay();
    	System.out.println(res);
	}

    private final Lock lock = new ReentrantLock();

    void increment() {

        lock.lock();

        try {

            count++;

        } finally {

            lock.unlock();
        }
    }
    
    String incrementDisplay() {

        return count +" - "+lock;
    }
}