package Thread;

public class ThreadLifeCycle {

    public static void main(String[] args)
            throws InterruptedException {

        Thread thread = new Thread(() -> {

            try {
                Thread.sleep(2000);
                System.out.println("Thread executing");

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });

        System.out.println(thread.getState());

        thread.start();

        System.out.println(thread.getState());

        thread.join();

        System.out.println(thread.getState());
    }
}
