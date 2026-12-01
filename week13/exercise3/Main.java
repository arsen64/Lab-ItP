public class Main {
    private static final int INCREMENTS = 1_000_000;

    public static void main(String[] args) throws InterruptedException {
        // race condition: the result is usually less than expected
        UnsafeCounter unsafe = new UnsafeCounter();
        Runnable unsafeTask = () -> {
            for (int i = 0; i < INCREMENTS; i++) {
                unsafe.increment();
            }
        };
        runTwoThreads(unsafeTask);
        System.out.println("Without synchronization: " + unsafe.getValue()
                + " (expected " + 2 * INCREMENTS + ", usually less)");

        // synchronized methods fix it
        Counter safe = new Counter();
        Runnable safeTask = () -> {
            for (int i = 0; i < INCREMENTS; i++) {
                safe.increment();
            }
        };
        runTwoThreads(safeTask);
        System.out.println("With synchronization:    " + safe.getValue()
                + " (expected " + 2 * INCREMENTS + ")");
    }

    private static void runTwoThreads(Runnable task) throws InterruptedException {
        Thread first = new Thread(task);
        Thread second = new Thread(task);
        first.start();
        second.start();
        first.join();     // wait for the threads
        second.join();
    }
}
