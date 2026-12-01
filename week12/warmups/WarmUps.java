import java.util.ArrayList;
import java.util.List;

public class WarmUps {
    public static void main(String[] args) {
        // 1. Does not compile: ">" works only with numbers. Fix: T extends Comparable<T>
        System.out.println(Algorithm.max(3, 7));
        System.out.println(Algorithm.max("apple", "banana"));

        // 2. Compiles: accepts a list of any subtype of Number
        List<Integer> integers = new ArrayList<>();
        integers.add(1);
        integers.add(2);
        print(integers);
        List<Double> doubles = new ArrayList<>();
        doubles.add(1.5);
        print(doubles);

        // 3. Does not compile: a static member can not use T. Fix: no generics
        System.out.println(Singleton.getInstance() == Singleton.getInstance());

        // 4. Compiles: Node<String> is a Comparable<String>
        Node<String> node = new Node<>();
        Comparable<String> comp = node;
        System.out.println(comp.compareTo("any"));
    }

    static void print(List<? extends Number> list) {
        for (Number n : list) {
            System.out.print(n + " ");
        }
        System.out.println();
    }
}

final class Algorithm {
    private Algorithm() {
    }

    public static <T extends Comparable<T>> T max(T x, T y) {
        return x.compareTo(y) > 0 ? x : y;
    }
}

class Singleton {
    private static Singleton instance = null;

    private Singleton() {
    }

    public static Singleton getInstance() {
        if (instance == null) {
            instance = new Singleton();
        }
        return instance;
    }
}

class Node<T> implements Comparable<T> {
    @Override
    public int compareTo(T obj) {
        return 0;
    }
}
