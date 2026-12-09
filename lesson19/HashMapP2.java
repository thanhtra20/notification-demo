package lesson19;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class HashMapP2 {
    static List<String> findMissingNested(List<String> a, List<String> b) {
        List<String> missing = new ArrayList<>();
        for (String x : a) {
            boolean foundInB = false;
            for (String y : b) {
                if (x.equals(y)) {
                    foundInB = true;
                    break;
                }
            }
            if (!foundInB) {
                missing.add(x);
            }
        }
        return missing;
    }

    static List<String> findMissingWithSet(List<String> a, List<String> b) {
        Set<String> setB = new HashSet<>(b);
        List<String> missing = new ArrayList<>();
        for (String x : a) {
            if (!setB.contains(x)) {
                missing.add(x);
            }
        }
        return missing;
    }

    public static void main(String[] args) {
        List<String> a = List.of("T1", "T2", "T3", "T4");
        List<String> b = List.of("T2", "T3", "T5");

        System.out.println("Missing (in A, not in B): " + findMissingWithSet(a, b));
        System.out.println("Extra   (in B, not in A): " + findMissingWithSet(b, a));
        System.out.println();

        int n = 30000;
        List<String> listA = new ArrayList<>();
        List<String> listB = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            listA.add("T" + i);
        }
        for (int i = 100; i < n + 100; i++) {
            listB.add("T" + i);
        }

        long start = System.currentTimeMillis();
        List<String> result1 = findMissingNested(listA, listB);
        long nestedMs = System.currentTimeMillis() - start;

        start = System.currentTimeMillis();
        List<String> result2 = findMissingWithSet(listA, listB);
        long setMs = System.currentTimeMillis() - start;

        System.out.println("Each list has " + n + " items");
        System.out.println("Nested loops: " + nestedMs + " ms (missing " + result1.size() + ")");
        System.out.println("Using Set   : " + setMs + " ms (missing " + result2.size() + ")");
    }
}
