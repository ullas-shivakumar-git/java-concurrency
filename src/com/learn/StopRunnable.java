package com.learn;

public class StopRunnable {
    
    public static class stopRunnable implements Runnable {
        private boolean stopRequested = false;

        public synchronized void requestStop() {
            this.stopRequested = true;
        }

        public synchronized boolean isStopRequested() {
            return this.stopRequested;
        }
        @Override 
        public void run() {
            System.out.println(Thread.currentThread().getName() + " is running");
            while (!isStopRequested()) {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
                System.out.println(". . .");
            }
            System.out.println("Thread has stopped");
        }
    }

    public static void main(String[] args) {
        stopRunnable worker = new stopRunnable();
        Thread thread = new Thread(worker, "stop-thread");
        thread.setDaemon(true); // will terminate the thread when main thread is terminated
        thread.start();

        try {
            Thread.sleep(2999);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        worker.requestStop();
        System.out.println("Stop requested");
    }
}
