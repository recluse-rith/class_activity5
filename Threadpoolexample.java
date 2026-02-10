import java.util.concurrent.*;

public class Threadpoolexample {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Please provide the number of tasks.");
            return;
        }
        int num = Integer.parseInt(args[0]);
        ExecutorService pool = Executors.newCachedThreadPool();

        for (int i = 0; i < num; i++) {
            pool.execute(new SimpleTask());
        }
        pool.shutdown(); // Initiates an orderly shutdown
    }
}