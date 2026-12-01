package hashmaps;

import java.util.HashSet;
import java.util.Set;

// Problem 3: Longest Consecutive Sequence
// Only start counting from numbers that have no smaller neighbour (n - 1 not present),
// so each element is visited at most twice. Time: O(n), Space: O(n)
public class LongestConsecutive {

    static int longestConsecutive(int[] arr) {
        Set<Integer> set = new HashSet<>();
        for (int number : arr) {
            set.add(number);
        }
        int longest = 0;
        for (int number : set) {
            if (!set.contains(number - 1)) {          // start of a sequence
                int current = number;
                int length = 1;
                while (set.contains(current + 1)) {
                    current++;
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }
        return longest;
    }

    public static void main(String[] args) {
        int[] arr = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length = " + longestConsecutive(arr));   // 4
        int[] arr2 = {9, 1, 4, 7, 3, -1, 0, 5, 8, -1, 6};
        System.out.println("Longest consecutive sequence length = " + longestConsecutive(arr2));  // 7
    }
}
