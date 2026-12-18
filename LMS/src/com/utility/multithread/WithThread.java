package com.utility.multithread;

public class WithThread {

    void main() throws InterruptedException {
        long startTime = System.currentTimeMillis();

        Thread thread1 = new Thread(() -> {
            try {
                uploadVideos("JAVA");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                uploadVideos("SQL");
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        thread1.start();
        thread2.start();

        thread1.join();
        thread2.join();

        IO.println("All uploads took " + (System.currentTimeMillis() - startTime) + " ms");
    }

    static void uploadVideos(String course) throws InterruptedException {
        for(int i = 1;i<=3;i++){
            IO.println("thread " + Thread.currentThread().getName() + " is uploading " + course + " video " + i);
            Thread.sleep(1000);
        }
    }

}
