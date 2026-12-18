package com.utility.multithread;

import java.util.concurrent.ThreadPoolExecutor;


/*
Race condition :- when the two threads(t1,t2) are working with the same ->  (Runnable runnable = () -> {
            for(int i =1;i<10000;i++){
                count++;
            }
        };)  ) means then the answer is unpredictable
 */

// to overcome this we use the synchronized

public class RaceCondition {
    static long count = 0;
    static void main() throws InterruptedException {

        Runnable runnable = () -> {
            for(int i =1;i<10000;i++){
                count++;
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
