package stacksqueues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

// Problem 4: Sliding Window Maximum using a Deque
// Time: O(n), Space: O(k)
public class SlidingWindowMaximum {

    static int[] maxInWindows(int[] arr, int k) {
        if (arr.length == 0 || k <= 0 || k > arr.length) {
            throw new IllegalArgumentException("Invalid array or window size");
        }
        int[] result = new int[arr.length - k + 1];
        Deque<Integer> deque = new ArrayDeque<>();    // indices, values in decreasing order

        for (int i = 0; i < arr.length; i++) {
            // Remove the index that is outside the current window
            if (!deque.isEmpty() && deque.peekFirst() <= i - k) {
                deque.pollFirst();
            }
            // Remove smaller elements from the back; they can never be a maximum
            while (!deque.isEmpty() && arr[deque.peekLast()] <= arr[i]) {
                deque.pollLast();
            }
            deque.offerLast(i);
            // The front of the deque is the maximum of the window
            if (i >= k - 1) {
                result[i - k + 1] = arr[deque.peekFirst()];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, -1, -3, 5, 3, 6, 7};
        int k = 3;
        System.out.println("Array : " + Arrays.toString(arr) + ", k = " + k);
        System.out.println("Maxima: " + Arrays.toString(maxInWindows(arr, k)));   // 3 3 5 5 6 7
    }
}
