package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import org.junit.jupiter.api.RepeatedTest;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class ProducerConsumerTest {

    @RepeatedTest(10)
    void testStorageFinalState() throws InterruptedException {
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

        int expected = 80;
        assertEquals(expected, storage.getItemsNumber(), "Storage should end with 80 items");
    }
}
