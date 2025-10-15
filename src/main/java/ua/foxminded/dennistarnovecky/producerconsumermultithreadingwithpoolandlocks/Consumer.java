package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

/**
 * Consumer removes items from the storage.
 */
public class Consumer implements Runnable {
    private final Storage storage;
    private final int iterations;

    public Consumer(Storage storage, int iterations) {
        this.storage = storage;
        this.iterations = iterations;
    }

    /** Runs the consumer, removing items from the storage. */
    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        int consumed = 0;
        try {
            for (int i = 0; i < iterations; i++) {
                try {
                    storage.removeItem(threadName);
                    consumed++;
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
            System.out.println(threadName + " consumed " + consumed + "/" + iterations + " items");
        } catch (Exception e) {
            System.err.println("Consumer " + threadName + " error: " + e.getMessage());
        }
    }
}
