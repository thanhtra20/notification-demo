package lesson19;

import java.util.HashSet;
import java.util.Set;

public class Duplicate {
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> existed = new HashSet<>();
        for (int x : nums) {
            if (!existed.add(x)) {
                return true;
            }
        }
        return false;
    }

}
