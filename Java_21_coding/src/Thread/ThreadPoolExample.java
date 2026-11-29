package Thread;

import java.util.concurrent.*;

public class ThreadPoolExample {

    public static void main(String[] args) {

        ThreadPoolExecutor executor =
            new ThreadPoolExecutor(
                2,
                5,
                60,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(10)
            );

        executor.submit(() ->
            System.out.println("Task executed")
        );

        executor.shutdown();
    }
}
