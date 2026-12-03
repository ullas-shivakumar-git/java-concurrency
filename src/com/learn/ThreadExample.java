package com.learn;

public class ThreadExample {

    public static class MyThread extends Thread {
        public void run() {
            System.out.println("Thread is running");
        }
    }

    public static void main(String[] args) {
        System.out.println("Main thread is running");
        MyThread thread = new MyThread();
        thread.start();
    }
}
