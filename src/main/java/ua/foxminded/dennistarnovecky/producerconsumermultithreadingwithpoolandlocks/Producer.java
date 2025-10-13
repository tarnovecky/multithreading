package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

public class Producer implements Runnable {

    private final Storage storage;

    public Producer(Storage storage) {
        this.storage = storage;
    }

    @Override
    public void run() {
        String threadName = Thread.currentThread().getName();
        try {
            for (int i = 0; i < 100; i++) {
                storage.addItem(threadName);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.err.println("Producer " + threadName + " interrupted.");
        }
    }
}
