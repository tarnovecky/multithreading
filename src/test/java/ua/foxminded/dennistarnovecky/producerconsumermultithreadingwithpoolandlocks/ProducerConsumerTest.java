package ua.foxminded.dennistarnovecky.producerconsumermultithreadingwithpoolandlocks;

import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ProducerConsumerTest {

    @RepeatedTest(10)
    void testStorageFinalState() throws InterruptedException {
        Storage storage = new Storage(0, 100);
        Simulation simulation = new Simulation();

        int producers = 10;
        int consumers = 2;
        int producerIterations = 100;
        int consumerIterations = 460;

        simulation.run(producers, consumers, producerIterations, consumerIterations, storage);

        int finalItems = storage.getItemsNumber();
        int expected = (producers * producerIterations) - (consumers * consumerIterations);

        assertEquals(expected, finalItems,
                "Expected " + expected + " items in storage, but got " + finalItems);
    }
}