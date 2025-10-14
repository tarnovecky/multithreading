package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.*;
import java.util.logging.Logger;

public class Main {

    private static final Logger logger = Logger.getLogger(Main.class.getName());

    public static void main(String[] args) throws InterruptedException {
        Storage storage = new Storage();

        int producersCount = 10;
        int consumersCount = 2;

        int corePoolSize = 4;         
        int maximumPoolSize = 12;      
        long keepAliveTime = 10L;     

        ThreadFactory threadFactory = new ThreadFactory() {
            private int counter = 1;
            @Override
            public Thread newThread(Runnable r) {
                Thread t = new Thread(r, "Worker-" + counter++);
                logger.info(() -> "Created new thread: " + t.getName());
                return t;
            }
        };

        try (ThreadPoolExecutor executor = new ThreadPoolExecutor(
                corePoolSize,
                maximumPoolSize,
                keepAliveTime,
                TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(),
                threadFactory
        )) {
            for (int i = 0; i < producersCount; i++) {
                executor.execute(new Producer(storage));
            }

            for (int i = 0; i < consumersCount; i++) {
                executor.execute(new Consumer(storage));
            }

            executor.shutdown();
            executor.awaitTermination(2, TimeUnit.MINUTES);
        }

        logger.info(() -> "Final items in storage: " + storage.getItemsNumber());
    }
}