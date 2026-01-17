class MyRunnable implements Runnable {
    public void run() {
        System.out.println("Thread running...");
    }
}
new Thread(new MyRunnable()).start();
