package assignment_2;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.PriorityQueue;
import java.util.Collections;

public class Assignment2 {

    // Question 1: Reverse a String using Stack.
    public static String reverseString(String str) {
        Stack<Character> stack = new Stack<Character>();
        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }
        String reverse = "";
        while (!stack.isEmpty()) {
            reverse = reverse + stack.pop();
        }
        return reverse;
    }

    // Question 2: Sort a Stack using only another Stack.
    // The stack is sorted in ascending order from bottom to top.
    public static Stack<Integer> sortStack(Stack<Integer> stack) {
        Stack<Integer> tempStack = new Stack<Integer>();
        while (!stack.isEmpty()) {
            int value = stack.pop();
            while (!tempStack.isEmpty() && tempStack.peek() > value) {
                stack.push(tempStack.pop());
            }
            tempStack.push(value);
        }
        return tempStack;
    }

    // Question 3: Reverse the order of elements in a Queue.
    public static Queue<Integer> reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<Integer>();
        while (!queue.isEmpty()) {
            stack.push(queue.remove());
        }
        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
        return queue;
    }

    // Question 4: Implement a Priority Queue.
    // The largest number has the highest priority and is removed first.
    public static void priorityQueueExample() {
        PriorityQueue<Integer> queue =
                new PriorityQueue<Integer>(Collections.reverseOrder());
        queue.add(3);
        queue.add(8);
        queue.add(1);
        queue.add(5);
        System.out.print("Priority Queue (highest priority first): ");
        while (!queue.isEmpty()) {
            System.out.print(queue.remove() + " ");
        }
        System.out.println();
    }

    // Question 5: Merge two sorted Queues into one sorted Queue.
    // Both queues must be sorted in ascending order.
    // This method removes elements from the original queues.
    public static Queue<Integer> mergeQueues(Queue<Integer> queue1,
                                             Queue<Integer> queue2) {
        Queue<Integer> mergedQueue = new LinkedList<Integer>();
        while (!queue1.isEmpty() && !queue2.isEmpty()) {
            if (queue1.peek() <= queue2.peek()) {
                mergedQueue.add(queue1.remove());
            } else {
                mergedQueue.add(queue2.remove());
            }
        }
        while (!queue1.isEmpty()) {
            mergedQueue.add(queue1.remove());
        }
        while (!queue2.isEmpty()) {
            mergedQueue.add(queue2.remove());
        }
        return mergedQueue;
    }

    // Main method to test all questions.
    public static void main(String[] args) {
        // Test Question 1
        String text = "DATA";
        System.out.println("Q1 - Reverse String: " + reverseString(text));

        // Test Question 2
        Stack<Integer> stack = new Stack<Integer>();
        stack.push(4);
        stack.push(1);
        stack.push(3);
        stack.push(2);
        Stack<Integer> sortedStack = sortStack(stack);
        System.out.println("Q2 - Sorted Stack: " + sortedStack);

        // Test Question 3
        Queue<Integer> queue = new LinkedList<Integer>();
        queue.add(10);
        queue.add(20);
        queue.add(30);
        queue.add(40);
        reverseQueue(queue);
        System.out.println("Q3 - Reversed Queue: " + queue);

        // Test Question 4
        priorityQueueExample();

        // Test Question 5
        Queue<Integer> firstQueue = new LinkedList<Integer>();
        firstQueue.add(1);
        firstQueue.add(4);
        firstQueue.add(7);
        Queue<Integer> secondQueue = new LinkedList<Integer>();
        secondQueue.add(2);
        secondQueue.add(3);
        secondQueue.add(8);
        Queue<Integer> result = mergeQueues(firstQueue, secondQueue);
        System.out.println("Q5 - Merged Sorted Queues: " + result);
    }
}
