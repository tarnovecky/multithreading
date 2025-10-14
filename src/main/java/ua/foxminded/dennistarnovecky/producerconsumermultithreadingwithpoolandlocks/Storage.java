package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.locks.*;
import java.util.logging.Logger;

public class Storage {

    private static final Logger logger = Logger.getLogger(Storage.class.getName());

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 100;
    private int itemsNumber = 0;

    private final Lock lock = new ReentrantLock(); // for conditions
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    private final ReadWriteLock rwLock = new ReentrantReadWriteLock(); // for optimized reading

    public void addItem(String threadName) throws InterruptedException {
        lock.lock();
        try {
            while (itemsNumber >= MAX_VALUE) {
                notFull.await();
            }
            itemsNumber++;
            logger.info(() -> String.format("[%s] Added 1 item → Total: %d", threadName, itemsNumber));
            notEmpty.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void removeItem(String threadName) throws InterruptedException {
        lock.lock();
        try {
            while (itemsNumber <= MIN_VALUE) {
                notEmpty.await();
            }
            itemsNumber--;
            logger.info(() -> String.format("[%s] Removed 1 item → Total: %d", threadName, itemsNumber));
            notFull.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public int getItemsNumber() {
        rwLock.readLock().lock();
        try {
            return itemsNumber;
        } finally {
            rwLock.readLock().unlock();
        }
    }
}
