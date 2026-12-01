public class Main {
    public static void main(String[] args) throws InterruptedException {
        // different locks for each case, the blocked threads never release theirs
        Object a = new Object();
        Object b = new Object();
        System.out.println("1) Different order of locks:");
        boolean stuck = run(
                () -> work("thread 1", a, b),
                () -> work("thread 2", b, a));
        System.out.println(stuck ? "   DEADLOCK: the threads are blocked forever" : "   finished");

        Object c = new Object();
        Object d = new Object();
        System.out.println("2) The same order of locks (fixed):");
        stuck = run(
                () -> work("thread 1", c, d),
                () -> work("thread 2", c, d));
        System.out.println(stuck ? "   DEADLOCK" : "   finished, no deadlock");
    }

    private static void work(String name, Object first, Object second) {
        synchronized (first) {
            System.out.println("   " + name + " took its first lock");
            pause(100);
            synchronized (second) {
                System.out.println("   " + name + " took both locks");
            }
        }
    }

    private static boolean run(Runnable first, Runnable second) throws InterruptedException {
        Thread t1 = new Thread(first);
        Thread t2 = new Thread(second);
        t1.setDaemon(true);     // so that the program can finish
        t2.setDaemon(true);
        t1.start();
        t2.start();
        t1.join(1000);
        t2.join(1000);
        return t1.isAlive() || t2.isAlive();
    }

    private static void pause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
