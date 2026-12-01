package stacksqueues;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

// Problem 3: Stock Span Problem
// Span of day i = number of consecutive days up to i with price <= price[i]
// Time: O(n) (each index is pushed and popped once), Space: O(n)
public class StockSpan {

    static int[] calculateSpan(int[] prices) {
        int[] span = new int[prices.length];
        Deque<Integer> stack = new ArrayDeque<>();    // indices of days with higher prices

        for (int i = 0; i < prices.length; i++) {
            // Remove all days with price less than or equal to today's price
            while (!stack.isEmpty() && prices[stack.peek()] <= prices[i]) {
                stack.pop();
            }
            // If the stack is empty, today's price is the highest so far
            span[i] = stack.isEmpty() ? i + 1 : i - stack.peek();
            stack.push(i);
        }
        return span;
    }

    public static void main(String[] args) {
        int[] prices = {100, 80, 60, 70, 60, 75, 85};
        System.out.println("Prices: " + Arrays.toString(prices));
        System.out.println("Spans : " + Arrays.toString(calculateSpan(prices)));   // 1 1 1 2 1 4 6
    }
}
