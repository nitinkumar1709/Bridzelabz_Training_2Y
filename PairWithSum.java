package hashmaps;

import java.util.HashSet;
import java.util.Set;

// Problem 2: Check for a pair with a given sum
// Time: O(n), Space: O(n)
public class PairWithSum {

    static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();       // numbers visited so far
        for (int number : arr) {
            if (seen.contains(target - number)) {
                System.out.println("Pair found: " + (target - number) + " + " + number + " = " + target);
                return true;
            }
            seen.add(number);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {8, 7, 2, 5, 3, 1};
        System.out.println("Target 10: " + hasPair(arr, 10));
        System.out.println("Target 100: " + hasPair(arr, 100));
    }
}
