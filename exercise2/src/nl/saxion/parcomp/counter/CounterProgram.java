package nl.saxion.parcomp.counter;

public class CounterProgram {


    public static void main(String[] args) throws InterruptedException {
        CounterProgram program = new CounterProgram();
        System.out.println(program.execute(15_000_000));
    }

    public int execute(int times) throws InterruptedException {
        Counter counter = new Counter();
        CounterRunner runner1 = new CounterRunner(counter, times);
        CounterRunner runner2 = new CounterRunner(counter, times);

        Thread thread1=new Thread(runner1);
        Thread thread2=new Thread(runner2);

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();


// run sequentially; what happens if they run concurrently in two threads?
//        runner1.run();
//        runner2.run();
        return counter.value();
    }

}



