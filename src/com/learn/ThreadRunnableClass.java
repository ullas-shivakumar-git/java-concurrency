package com.learn;

public class ThreadRunnableClass {
    
    public static class MyRunnable implements Runnable {
        @Override 
    
        public void run() {
            System.out.println("Runnable thread is running");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread is running");
        Thread thread = new Thread( new MyRunnable());
        thread.start();
    }
}
