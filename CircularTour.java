package stacksqueues;

import java.util.ArrayDeque;
import java.util.Queue;

// Problem 5: Circular Tour (petrol pumps)
// A queue holds the pumps of the current tour. If the surplus petrol becomes
// negative, pumps are removed from the front until the surplus is not negative.
// Time: O(n), Space: O(n)
public class CircularTour {

    // Returns the starting pump index, or -1 if the tour is not possible
    static int findStart(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> tour = new ArrayDeque<>();
        int surplus = 0;
        int next = 0;          // next pump to add to the tour
        int visited = 0;       // number of pumps processed (stops infinite loops)

        while (tour.size() < n && visited < 2 * n) {
            // Add the next pump to the tour
            tour.offer(next);
            surplus += petrol[next] - distance[next];
            next = (next + 1) % n;
            visited++;

            // Not enough petrol: drop pumps from the front of the queue
            while (surplus < 0 && !tour.isEmpty()) {
                int removed = tour.poll();
                surplus -= petrol[removed] - distance[removed];
            }
        }
        return tour.size() == n ? tour.peek() : -1;
    }

    public static void main(String[] args) {
        int[] petrol = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        int start = findStart(petrol, distance);
        System.out.println(start == -1 ? "No tour possible" : "Start at pump index " + start);   // 1

        int[] petrol2 = {1, 2, 3};
        int[] distance2 = {4, 5, 6};
        int start2 = findStart(petrol2, distance2);
        System.out.println(start2 == -1 ? "No tour possible" : "Start at pump index " + start2);
    }
}
