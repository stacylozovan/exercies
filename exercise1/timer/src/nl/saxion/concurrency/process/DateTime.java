package nl.saxion.concurrency.process;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class DateTime implements Runnable {
    private final String threadName;

    public DateTime(String threadName) {
        this.threadName = threadName;
    }
    @Override
    public void run() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("H:mm:ss");
        while (true) {
            LocalDateTime date = LocalDateTime.now();
            String text = date.format(formatter);
            System.out.println("[" + threadName + "] It is now " + text);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("[" + threadName + "] Timer interrupted.");
                break;
            }
        }
    }
}
