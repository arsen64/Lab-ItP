import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WarmUps {
    public static void main(String[] args) throws InterruptedException {
        // 1. A lambda with one parameter o, returns o.toString(); fits Function<Object, String>
        Function<Object, String> toText = (o) -> o.toString();
        System.out.println(toText.apply(42));

        // 2. A reference to the static method String.valueOf, same as x -> String.valueOf(x)
        Function<Object, String> valueOf = String::valueOf;
        Function<Object, String> sameThing = o -> String.valueOf(o);
        System.out.println(valueOf.apply(3.5) + " " + sameThing.apply(null));

        // 3. No: the stream does not change the set, collect() makes a new one
        Set<Integer> numbers = new HashSet<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        Set<Integer> even = numbers.stream().filter(n -> n % 2 == 0).collect(Collectors.toSet());
        System.out.println("original: " + numbers + ", filtered: " + even);

        // 4. Only one abstract method, default and static methods can be any number
        // 5. Runnable is the task, Thread is the worker; Runnable is better (the class can extend another one)
        // 6. start() runs run() in a new thread, run() is an ordinary call in the current thread
        Runnable printThread = () -> System.out.println("  running in: " + Thread.currentThread().getName());
        Thread thread = new Thread(printThread, "worker");
        System.out.println("run():");
        thread.run();
        System.out.println("start():");
        thread.start();
        thread.join();

        // 7. Only this thread stops, the other threads go on
        Thread failing = new Thread(() -> {
            throw new IllegalStateException("something went wrong in the thread");
        }, "failing");
        failing.setUncaughtExceptionHandler((t, e) ->
                System.out.println("  thread '" + t.getName() + "' died: " + e.getMessage()));
        failing.start();
        failing.join();
        System.out.println("main thread is still alive");
    }
}
