package com.utility.multithread;

public class SychronizedDemo {

    static long count = 0;

    synchronized static void increment(){
        count++;
    }
    static void main() throws InterruptedException {

        Runnable runnable = () -> {
            for(int i =1;i<=10000;i++){
                increment();
            }
        };

        Thread t1 = new Thread(runnable);

        Thread t2 = new Thread(runnable);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        IO.println(count);
        IO.println("the actual count is 20000");
    }

}
