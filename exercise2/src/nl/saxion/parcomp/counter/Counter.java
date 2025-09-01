package nl.saxion.parcomp.counter;

public class Counter {
    private int c;

    public Counter() {
        c = 0;
    }

    public void increment() {
        c = c + 1;
    }

    public void decrement() {
        c--;
    }

    public int value() {
        return c;
    }
}
