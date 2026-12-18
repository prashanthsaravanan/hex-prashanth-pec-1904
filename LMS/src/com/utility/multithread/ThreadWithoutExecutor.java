package com.utility.multithread;

public class ThreadWithoutExecutor {
    static String[] emails = {"harry@gmail.com", "ron@gmail.com", "hermione@gmail.com",
            "neville@gmail.com", "ginni@gmail.com"};

    static void main() {
        for(String email : emails){
            Thread thread = new Thread(() -> {
                try {
                    sendemail(email);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            });
            thread.start();
        }
    }

    private static void sendemail(String email) throws InterruptedException {
        if(email.equals("ron@gmail.com")){
            Thread.sleep(500000);
        }
        IO.println(Thread.currentThread().getName() + " thread send mail to " + email);
    }
}
