class MyThread extends Thread {

    // run() method
    public void run() {

        // Print message multiple times
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " is running");
        }
    }
}

class ThreadCreation {
    public static void main(String[] args) {

        // Create thread objects
        MyThread thread1 = new MyThread();
        MyThread thread2 = new MyThread();

        // Set thread names
        thread1.setName("Thread 1");
        thread2.setName("Thread 2");

        // Start threads
        thread1.start();
        thread2.start();
    }
}