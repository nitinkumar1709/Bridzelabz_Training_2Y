package hashmaps;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

// Problem 5: Two Sum - return the indices of the two numbers that add up to the target
// Time: O(n), Space: O(n)
public class TwoSum {

    static int[] twoSum(int[] arr, int target) {
        Map<Integer, Integer> indexOf = new HashMap<>();    // value -> index
        for (int i = 0; i < arr.length; i++) {
            int needed = target - arr[i];
            if (indexOf.containsKey(needed)) {
                return new int[]{indexOf.get(needed), i};
            }
            indexOf.put(arr[i], i);
        }
        return new int[]{};                                  // no pair found
    }

    public static void main(String[] args) {
        int[] arr = {2, 7, 11, 15};
        System.out.println("Target 9 -> indices " + Arrays.toString(twoSum(arr, 9)));      // [0, 1]
        int[] arr2 = {3, 2, 4};
        System.out.println("Target 6 -> indices " + Arrays.toString(twoSum(arr2, 6)));     // [1, 2]
        System.out.println("Target 100 -> indices " + Arrays.toString(twoSum(arr, 100)));  // []
    }
}
