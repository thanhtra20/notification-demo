package lesson18;

public class BigO {
    static int o1(int[] arr) {
        return arr[0];
    }

    static long oN(int[] arr) {
        long sum = 0;
        for (int x : arr) {
            sum += x;
        }
        return sum;
    }

    static long oN2(int[] arr) {
        long count = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                count += arr[i] ^ arr[j];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] sizes = { 1000, 10000, 100000 };

        for (int n : sizes) {
            int[] arr = new int[n];
            for (int i = 0; i < n; i++)
                arr[i] = i;

            long start, end;
            long sink = 0; 

            start = System.nanoTime();
            sink += o1(arr);
            end = System.nanoTime();
            System.out.printf("n = %,d%n", n);
            System.out.printf("  O(1):  %,d ns%n", end - start);

            start = System.nanoTime();
            sink += oN(arr);
            end = System.nanoTime();
            System.out.printf("  O(n):  %,d ns%n", end - start);

            start = System.nanoTime();
            sink += oN2(arr);
            end = System.nanoTime();
            System.out.printf("  O(n²): %,d ns (%.3f ms)%n", end - start, (end - start) / 1e6);

            System.out.println("  (sink = " + sink + ")\n");
        }
    }
}
