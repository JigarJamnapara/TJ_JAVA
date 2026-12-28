public class TJ_90_Thread_States {

    public static void main(String[] args) {

        // 1. NEW STATE
        // Thread object is created but start() is not called.
        Thread t1 = new Thread(() -> {
            System.out.println("Thread is running");
        });

        System.out.println("NEW: " + t1.getState());


        // 2. RUNNABLE STATE
        // After calling start(), the thread enters RUNNABLE state.
        // It may be running or waiting for CPU execution.
        t1.start();

        System.out.println("After start(): " + t1.getState());


        // 3. TIMED_WAITING STATE
        // sleep() puts the thread into TIMED_WAITING state
        // for the specified time.
        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(2000); // Wait for 2 seconds
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        });

        t2.start();


        // 4. BLOCKED STATE
        // A thread enters BLOCKED state when it tries to acquire
        // a synchronized lock that another thread already holds.
        Object lock = new Object();

        Thread t3 = new Thread(() -> {
            synchronized (lock) {
                try {
                    Thread.sleep(3000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        Thread t4 = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Thread 4 acquired lock");
            }
        });

        t3.start();
        t4.start();


        // 5. WAITING STATE
        // wait() puts a thread into WAITING state until another
        // thread calls notify() or notifyAll() on the same object.
        Object obj = new Object();

        Thread t5 = new Thread(() -> {
            synchronized (obj) {
                try {
                    obj.wait();
                    System.out.println("Thread 5 resumed");
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });

        t5.start();


        // 6. TERMINATED STATE
        // A thread enters TERMINATED state when its run() method
        // completes execution.
        try {
            t1.join(); // Wait until t1 finishes
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("TERMINATED: " + t1.getState());
    }
}

/*
Quick revision table

Thread state ===> Example ===> Meaning
NEW ===> new Thread() ===> Created
RUNNABLE ===> start() ===> Ready/running
BLOCKED ===> synchronized lock unavailable ===> Waiting for lock
WAITING ===> wait(), join() ===> Waiting indefinitely
TIMED_WAITING ===> sleep(2000) ===> Waiting for specified time
TERMINATED ===> run() completes ===> Execution finished
=====================================================================================
Important interview points
=> Java has exactly 6 official thread states in Thread.State.
=> sleep() causes TIMED_WAITING.
=> wait() causes WAITING.
=> join() without a timeout causes WAITING.
=> join(time) causes TIMED_WAITING.
=> A thread cannot be started twice.
=> RUNNABLE includes both ready-to-run and actually running states.

Remember: Java does not have a separate RUNNING state. Running is included in RUNNABLE.
===========================================================================================

*/