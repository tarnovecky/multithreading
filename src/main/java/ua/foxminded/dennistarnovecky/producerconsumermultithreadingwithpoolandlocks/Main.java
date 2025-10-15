package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

/**
 * Main class to start the producer-consumer simulation.
 */
public class Main {
    public static void main(String[] args) throws InterruptedException {
        Storage storage = new Storage(0, 100);
        Simulation simulation = new Simulation();
        simulation.run(10, 2, 100, 460, storage);
    }
}