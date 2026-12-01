package stacksqueues;

import java.util.ArrayDeque;
import java.util.Deque;

// Problem 2: Sort a Stack using Recursion (ascending order from bottom to top,
// so the largest element is on top)
// Time: O(n^2), Space: O(n) recursion stack
public class SortStackRecursion {

    // Sort so that the largest element is at the top of the stack
    static void sortStack(Deque<Integer> stack) {
        // Base case: empty or single element stack is sorted
        if (stack.size() <= 1) {
            return;
        }
        int top = stack.pop();       // remove the top element
        sortStack(stack);            // sort the remaining stack
        insertSorted(stack, top);    // insert the removed element at the right place
    }

    // Insert 'value' so that the stack stays sorted (largest on top)
    static void insertSorted(Deque<Integer> stack, int value) {
        if (stack.isEmpty() || stack.peek() <= value) {
            stack.push(value);
            return;
        }
        int top = stack.pop();
        insertSorted(stack, value);
        stack.push(top);
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] values = {34, 3, 31, 98, 92, 23};
        for (int v : values) {
            stack.push(v);           // last pushed element is the top
        }
        System.out.println("Before (top first): " + stack);
        sortStack(stack);
        System.out.println("After  (top first): " + stack + "   (ascending from bottom to top)");
    }
}
