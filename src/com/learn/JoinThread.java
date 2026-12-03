package com.learn;

public class JoinThread {
    public static void main(String[] args){
            Runnable runnable = () -> {
            System.out.println("Runnable thread started");
                for(int i = 0; i < 5; i++) {
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }   
                    System.out.println("Thread is running: " + i);
                }
            System.out.println("Thread name: " + Thread.currentThread().getName());
        };

        Thread thread = new Thread(runnable, "join-thread");
        thread.setDaemon(true); // will terminate the thread when main thread is terminated
        thread.start();

        try {
            thread.join(); // main thread will wait for the join-thread to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

    }
}
