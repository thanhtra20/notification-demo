package lesson17;

public class SofLesson {
    static void recurse(int n) {
        System.out.println("How deep:" + n);
        recurse(n + 1);
    }

    public static void main(String[] args) {
        recurse(1);
    }
}
