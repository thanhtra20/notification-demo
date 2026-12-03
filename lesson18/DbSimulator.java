package lesson18;

import java.util.*;

public class DbSimulator {

    static class FakeDb {
        static final int LATENCY_MS = 5;

        String findById(int id) {
            sleep();
            return "User-" + id;
        }

        Map<Integer, String> findAllByIds(List<Integer> ids) {
            sleep();
            Map<Integer, String> result = new HashMap<>();
            for (int id : ids) {
                result.put(id, "User-" + id);
            }
            return result;
        }

        private void sleep() {
            try {
                Thread.sleep(LATENCY_MS);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        FakeDb db = new FakeDb();
        int n = 1_000;

        List<Integer> ids = new ArrayList<>();
        for (int i = 0; i < n; i++) ids.add(i);

        long start = System.nanoTime();
        Map<Integer, String> result1 = new HashMap<>();
        for (int id : ids) {
            result1.put(id, db.findById(id));
        }
        long loopTime = System.nanoTime() - start;

        start = System.nanoTime();
        Map<Integer, String> result2 = db.findAllByIds(ids);
        long batchTime = System.nanoTime() - start;

        System.out.printf("n = %,d%n", n);
        System.out.printf("Gọi trong vòng lặp (%,d lần gọi DB): %,.1f ms%n", n, loopTime / 1e6);
        System.out.printf("Gọi 1 lần cho cả danh sách (1 lần gọi DB): %,.1f ms%n", batchTime / 1e6);
        System.out.printf("Nhanh hơn khoảng %.0f lần%n", (double) loopTime / batchTime);
        System.out.println("Kết quả giống nhau? " + result1.equals(result2));
    }
}
