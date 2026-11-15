package lesson17;

import java.util.ArrayList;
import java.util.List;

public class LeakLesson {

    private static final List<byte[]> LEAK = new ArrayList<>();

    public static void main(String[] args) {
        int count = 0;
        try {
            while (true) {
                LEAK.add(new byte[1024 * 1024]);
                count++;
            }
        } catch (OutOfMemoryError e) {
            int added = count;
            LEAK.clear();
            System.out.println("Before erroring: " + added);
            e.printStackTrace(System.out);
        }
    }
}

