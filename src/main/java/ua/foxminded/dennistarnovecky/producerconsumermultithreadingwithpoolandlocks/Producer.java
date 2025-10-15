package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;


/**
 * Producer adds items to the storage.
 */
public class Producer implements Runnable {
    private final Storage storage;
    private final int iterations;

    public Producer(Storage storage, int iterations) {
        this.storage = storage;
        this.iterations = iterations;
    }

    /** Runs the producer thread, adding items to the storage. */
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        try {
            for (int i = 0; i < iterations; i++) { 
                storage.addItem(threadName);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
