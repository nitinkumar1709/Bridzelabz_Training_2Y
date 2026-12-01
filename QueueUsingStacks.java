package stacksqueues;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

// Problem 1: Implement a Queue using two Stacks
// enqueue = O(1), dequeue = amortized O(1) (each element moves between stacks at most once)
public class QueueUsingStacks {
    private final Deque<Integer> inStack = new ArrayDeque<>();    // receives new elements
    private final Deque<Integer> outStack = new ArrayDeque<>();   // gives elements in FIFO order

    public void enqueue(int value) {
        inStack.push(value);
    }

    public int dequeue() {
        shiftIfNeeded();
        if (outStack.isEmpty()) {
            throw new NoSuchElementException("Queue underflow: queue is empty");
        }
        return outStack.pop();
    }

    public int peek() {
        shiftIfNeeded();
        if (outStack.isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return outStack.peek();
    }

    public boolean isEmpty() {
        return inStack.isEmpty() && outStack.isEmpty();
    }

    public int size() {
        return inStack.size() + outStack.size();
    }

    // Move all elements only when outStack is empty (reverses the order)
    private void shiftIfNeeded() {
        if (outStack.isEmpty()) {
            while (!inStack.isEmpty()) {
                outStack.push(inStack.pop());
            }
        }
    }

    public static void main(String[] args) {
        QueueUsingStacks queue = new QueueUsingStacks();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        System.out.println("Dequeue: " + queue.dequeue());   // 10
        queue.enqueue(40);
        System.out.println("Peek   : " + queue.peek());      // 20
        System.out.println("Dequeue: " + queue.dequeue());   // 20
        System.out.println("Dequeue: " + queue.dequeue());   // 30
        System.out.println("Dequeue: " + queue.dequeue());   // 40
        System.out.println("Empty  : " + queue.isEmpty());
        try {
            queue.dequeue();
        } catch (NoSuchElementException e) {
            System.out.println("Handled: " + e.getMessage());
        }
    }
}
