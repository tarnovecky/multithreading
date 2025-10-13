package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Storage {

    private static final int MIN_VALUE = 0;
    private static final int MAX_VALUE = 100;
    private int itemsNumber = 0;

    private final Lock lock = new ReentrantLock();
    private final Condition notFull = lock.newCondition();
    private final Condition notEmpty = lock.newCondition();

    public void addItem(String threadName) throws InterruptedException {
        lock.lock();
        try {
            while (itemsNumber >= MAX_VALUE) {
                notFull.await();
            }
            itemsNumber++;
            System.out.printf("[%s] Added 1 item. Total: %d%n", threadName, itemsNumber);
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
            System.out.printf("[%s] Removed 1 item. Total: %d%n", threadName, itemsNumber);
            notFull.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public int getItemsNumber() {
        lock.lock();
        try {
            return itemsNumber;
        } finally {
            lock.unlock();
        }
    }
}
