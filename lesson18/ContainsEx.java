package lesson18;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;
import java.util.TreeSet;

public class ContainsEx {
    static final int N = 100_000;
    static final int LOOKUPS = 10_000;

    static long measure(Collection<Integer> c, int[] keys) {
        int hits = 0;
        long start = System.nanoTime();
        for (int k : keys) {
            if (c.contains(k)) hits++;
        }
        long end = System.nanoTime();
        if (hits < 0) System.out.println(hits);
        return end - start;
    }

    public static void main(String[] args) {
        List<Integer> arrayList = new ArrayList<>();
        Set<Integer> hashSet = new HashSet<>();
        Set<Integer> treeSet = new TreeSet<>();

        for (int i = 0; i < N; i++) {
            arrayList.add(i);
            hashSet.add(i);
            treeSet.add(i);
        }

        Random rnd = new Random(42);
        int[] keys = new int[LOOKUPS];
        for (int i = 0; i < LOOKUPS; i++) keys[i] = rnd.nextInt(N);

        measure(arrayList, keys);
        measure(hashSet, keys);
        measure(treeSet, keys);

        long tList = measure(arrayList, keys);
        long tHash = measure(hashSet, keys);
        long tTree = measure(treeSet, keys);

        System.out.printf("n = %,d, %,d lần contains%n", N, LOOKUPS);
        System.out.printf("ArrayList: %,10.2f ms%n", tList / 1e6);
        System.out.printf("HashSet:   %,10.2f ms%n", tHash / 1e6);
        System.out.printf("TreeSet:   %,10.2f ms%n", tTree / 1e6);
    }
    
}
