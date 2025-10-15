package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.locks.*;
import java.util.logging.Logger;

/**
 * Storage class that holds items and manages concurrent access using locks and
 * conditions.
 */
public class Storage {
    private static final Logger logger = Logger.getLogger(Storage.class.getName());

    private final int minValue;
    private final int maxValue;
    private int itemsNumber = 0;
    private boolean finished = false;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public Storage(int minValue, int maxValue) {
        this.minValue = minValue;
        this.maxValue = maxValue;
    }

    /** Adds an item to the storage, waiting if necessary. */
    public void addItem(String threadName) throws InterruptedException {
        lock.lock();
        try {
            while (itemsNumber >= maxValue && !finished) {
                notFull.await();
            }
            if (finished)
                return;

            itemsNumber++;
            logger.info(() -> String.format("[%s] Added 1 item → Total: %d", threadName, itemsNumber));
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }

    /** Removes an item from the storage, waiting if necessary. */
    public void removeItem(String threadName) throws InterruptedException {
        lock.lock();
        try {
            while (itemsNumber <= minValue) {
                if (finished) {
                    throw new InterruptedException("Storage finished, cannot remove more items");
                }
                notEmpty.await();
            }

            itemsNumber--;
            logger.info(() -> String.format("[%s] Removed 1 item → Total: %d", threadName, itemsNumber));
            notFull.signalAll();
        } finally {
            lock.unlock();
        }
    }

    /** Marks the storage as finished, waking all waiting threads. */
    public void finish() {
        lock.lock();
        try {
            finished = true;
            notFull.signalAll();
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }
    /** Returns the current number of items in the storage. */
    public int getItemsNumber() {
        lock.lock();
        try {
            return itemsNumber;
        } finally {
            lock.unlock();
        }
    }
}