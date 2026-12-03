package com.learn;

public class ThreadRunnableInterface {
    
    public static void main(String[] args) {
        Runnable runnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Runnable thread is running");
            }
        };

        Thread thread = new Thread(runnable);
        thread.start();
    }
}
