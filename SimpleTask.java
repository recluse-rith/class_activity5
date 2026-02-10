public class SimpleTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Executing Task on: " + Thread.currentThread().getName());
        try {
            Thread.sleep(1000); // Simulate some work
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
