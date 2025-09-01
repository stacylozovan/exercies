package nl.saxion.parcomp.counter;

public class CounterRunner implements Runnable {

    private final Counter counter;
    private final int times;

    public CounterRunner(Counter counter, int times) {
        this.counter = counter;
        this.times = times;
    }

    @Override
    public void run() {
        for (int i = 0; i < times; i++) {
            counter.increment();
        }
    }
}
