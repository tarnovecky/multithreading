package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/**
 * Simulation sets up and runs the producer-consumer scenario using a thread
 * pool.
 */
public class Simulation {
    private static final Logger logger = Logger.getLogger(Simulation.class.getName());

    public void run(int producers, int consumers, int producerIterations, int consumerIterations, Storage storage)
            throws InterruptedException {

        CountDownLatch allProducersDone = new CountDownLatch(producers);
        CountDownLatch allConsumersDone = new CountDownLatch(consumers);

        try (ThreadPoolExecutor executor = new ThreadPoolExecutor(
                producers + consumers,
                producers + consumers,
                10L, TimeUnit.SECONDS,
                new LinkedBlockingQueue<>(),
                r -> new Thread(r, "Worker-" + System.nanoTime()))) {

            // Start producers
            for (int i = 0; i < producers; i++) {
                executor.execute(() -> {
                    try {
                        new Producer(storage, producerIterations).run();
                    } finally {
                        allProducersDone.countDown();
                    }
                });
            }

            // Start consumers
            for (int i = 0; i < consumers; i++) {
                executor.execute(() -> {
                    try {
                        new Consumer(storage, consumerIterations).run();
                    } finally {
                        allConsumersDone.countDown();
                    }
                });
            }

            // Wait for all producers to finish
            allProducersDone.await();
            logger.info("All producers finished, marking storage as finished");
            storage.finish();

            // Wait for all consumers to finish (they should exit quickly now)
            if (!allConsumersDone.await(5, TimeUnit.SECONDS)) {
                logger.warning("Some consumers didn't finish in time, forcing shutdown");
                executor.shutdownNow();
            } else {
                executor.shutdown();
            }

            if (!executor.awaitTermination(2, TimeUnit.SECONDS)) {
                executor.shutdownNow();
            }
        }

        logger.info(() -> "Simulation complete. Final items: " + storage.getItemsNumber());
    }
}