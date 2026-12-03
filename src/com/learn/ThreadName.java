package com.learn;

public class ThreadName {
    
    public static void main(String[] args) {
        Runnable runnable = () -> {
            System.out.println("Runnable thread is running");
            System.out.println("Thread name: " + Thread.currentThread().getName());
        };
        Thread thread = new Thread(runnable, "only-thread");
        thread.start();
    }
}
