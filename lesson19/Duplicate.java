package lesson19;

import java.util.HashSet;
import java.util.Set;

public class Duplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> existed = new HashSet<>();
        for (int x : nums) {
            if (!existed.contains(x)) {
                return false;
            }
        }
        return true;
    }

}
