package com.learn;

public class ThreadJavaLambda {
    
    public static void main(String[] args) {
        Runnable runnable = () -> System.out.println("Runnable thread is running");
        Thread thread = new Thread(runnable);
        thread.start();
    }
}
