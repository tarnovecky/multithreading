package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

public class Consumer implements Runnable {

    private final Storage storage;

    public Consumer(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        try {
            for (int i = 0; i < 460; i++) {
                storage.removeItem(threadName);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Consumer " + threadName + " interrupted.");
        }
    }
}
