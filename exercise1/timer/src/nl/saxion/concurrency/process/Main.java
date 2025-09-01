package nl.saxion.concurrency.process;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Main {
        public static void main(String[] args) throws InterruptedException {
            Thread t1 = new Thread(new DateTime("Timer-1"));
            Thread t2 = new Thread(new DateTime("Timer-2"));

            t1.start();
            t2.start();

            t1.join();
            t2.join();
        }
    }

