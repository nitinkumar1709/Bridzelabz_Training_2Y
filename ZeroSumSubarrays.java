package hashmaps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Problem 1: Find all subarrays with zero sum
// Cumulative sum -> list of indices where it occurred. If a sum repeats, the
// elements between the two occurrences add up to zero.
// Time: O(n + number of subarrays), Space: O(n)
public class ZeroSumSubarrays {

    static List<int[]> findZeroSumSubarrays(int[] arr) {
        List<int[]> result = new ArrayList<>();
        Map<Integer, List<Integer>> sumIndexes = new HashMap<>();
        int sum = 0;

        // Sum 0 before the first element (index -1) handles subarrays starting at 0
        sumIndexes.computeIfAbsent(0, key -> new ArrayList<>()).add(-1);

        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (sumIndexes.containsKey(sum)) {
                for (int start : sumIndexes.get(sum)) {
                    result.add(new int[]{start + 1, i});      // subarray from start+1 to i
                }
            }
            sumIndexes.computeIfAbsent(sum, key -> new ArrayList<>()).add(i);
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {6, 3, -1, -3, 4, -2, 2, 4, 6, -12, -7};
        System.out.println("Array: " + Arrays.toString(arr));
        List<int[]> subarrays = findZeroSumSubarrays(arr);
        if (subarrays.isEmpty()) {
            System.out.println("No zero-sum subarray found.");
        }
        for (int[] range : subarrays) {
            System.out.println("Indexes " + range[0] + " to " + range[1] + " : "
                    + Arrays.toString(Arrays.copyOfRange(arr, range[0], range[1] + 1)));
        }
    }
}
