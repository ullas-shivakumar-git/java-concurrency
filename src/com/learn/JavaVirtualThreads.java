package com.learn;

import java.util.ArrayList;

public class JavaVirtualThreads {
    public static final int NUM_THREADS = 1000;

    public static void main(String[] args) {
        ArrayList<Thread> threads = new ArrayList<>();

        for (int i = 0; i < NUM_THREADS; i++) {
            int threadNumber = i + 1;
            Thread thread = Thread.ofVirtual().start(() -> {

                System.out.println("Virtual thread is running: " + threadNumber);
            });
            threads.add(thread);
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    
}
