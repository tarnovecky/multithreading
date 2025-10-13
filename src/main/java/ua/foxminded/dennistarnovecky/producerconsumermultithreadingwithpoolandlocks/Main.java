package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Storage storage = new Storage();

        int producersCount = 10;
        int consumersCount = 2;

        ExecutorService executor = Executors.newFixedThreadPool(producersCount + consumersCount);

        for (int i = 0; i < producersCount; i++) {
            executor.execute(new Producer(storage));
        }

        for (int i = 0; i < consumersCount; i++) {
            executor.execute(new Consumer(storage));
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println("Final items in storage: " + storage.getItemsNumber());
    }
}
