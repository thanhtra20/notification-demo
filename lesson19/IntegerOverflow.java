package lesson19;

import java.util.ArrayList;
import java.util.List;

public class IntegerOverflow {
    public static void main(String[] args) {
        int a = Integer.MIN_VALUE; // số nhỏ nhất của int: -2.147.483.648
        int b = 1;
        System.out.println("a - b = " + (a - b));
        System.out.println("Integer.compare(a, b) = " + Integer.compare(a, b));

        List<Integer> l1 = new ArrayList<>(List.of(5, Integer.MIN_VALUE, 1, 3));
        l1.sort((x, y) -> x - y);
        System.out.println("False:  " + l1);

        List<Integer> l2 = new ArrayList<>(List.of(5, Integer.MIN_VALUE, 1, 3));
        l2.sort((x, y) -> Integer.compare(x, y));
        System.out.println("True: " + l2);
    }
}
