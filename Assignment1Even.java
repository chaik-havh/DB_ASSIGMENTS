package assignment_1;

import java.util.Random;

public class Assignment1Even {
    static class SNode {
        int data; SNode next;
        SNode(int data) { this.data = data; }
    }
    static class DNode {
        int data; DNode prev, next;
        DNode(int data) { this.data = data; }
    }
    static class CNode {
        int data; CNode next;
        CNode(int data) { this.data = data; }
    }

    // Question 2: Remove a random element from an array.
    // Returns a new array without the selected element.
    public static int[] removeRandomElement(int[] arr) {
        if (arr == null || arr.length == 0) return arr;
        int randomIndex = new Random().nextInt(arr.length);
        int[] result = new int[arr.length - 1];
        for (int i = 0, j = 0; i < arr.length; i++) {
            if (i != randomIndex) result[j++] = arr[i];
        }
        return result;
    }

    // Question 4: Reverse an array in place.
    public static void reverseArray(int[] arr) {
        if (arr == null) return;
        int left = 0, right = arr.length - 1;
        while (left < right) {
            int temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;
            left++; right--;
        }
    }

    // Question 6: Rotate a singly linked list to the right by k places.
    public static SNode rotateRight(SNode head, int k) {
        if (head == null || head.next == null || k <= 0) return head;
        int length = 1;
        SNode tail = head;
        while (tail.next != null) { tail = tail.next; length++; }
        k %= length;
        if (k == 0) return head;
        tail.next = head;
        int steps = length - k - 1;
        SNode newTail = head;
        for (int i = 0; i < steps; i++) newTail = newTail.next;
        SNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }

    // Question 8: Return the index of a value in a singly linked list, or -1.
    public static int indexOf(SNode head, int value) {
        int index = 0;
        for (SNode current = head; current != null; current = current.next) {
            if (current.data == value) return index;
            index++;
        }
        return -1;
    }

    // Question 10: Remove duplicates from a doubly linked list.
    // Keeps the first occurrence; does not use an extra data structure.
    public static DNode removeDuplicates(DNode head) {
        for (DNode current = head; current != null; current = current.next) {
            DNode runner = current.next;
            while (runner != null) {
                if (runner.data == current.data) {
                    DNode duplicate = runner;
                    runner = runner.next;
                    if (duplicate.prev != null) duplicate.prev.next = duplicate.next;
                    if (duplicate.next != null) duplicate.next.prev = duplicate.prev;
                } else {
                    runner = runner.next;
                }
            }
        }
        return head;
    }

    // Question 12: Search in a doubly linked list; return position or -1.
    public static int searchDoublyLinkedList(DNode head, int value) {
        int position = 0;
        for (DNode current = head; current != null; current = current.next) {
            if (current.data == value) return position;
            position++;
        }
        return -1;
    }

    // Question 14: Delete a node at a specific zero-based position in a circular list.
    public static CNode deleteCircularAtPosition(CNode head, int position) {
        if (head == null || position < 0) return head;
        if (position == 0) {
            if (head.next == head) return null;
            CNode tail = head;
            while (tail.next != head) tail = tail.next;
            CNode newHead = head.next;
            tail.next = newHead;
            return newHead;
        }
        CNode previous = head;
        for (int i = 0; i < position - 1; i++) {
            previous = previous.next;
            if (previous == head) return head;
        }
        CNode target = previous.next;
        if (target == head) return head;
        previous.next = target.next;
        return head;
    }

    static class CircularSplit {
        CNode firstHalf, secondHalf;
        CircularSplit(CNode firstHalf, CNode secondHalf) {
            this.firstHalf = firstHalf;
            this.secondHalf = secondHalf;
        }
    }

    // Question 16: Split a circular list into two circular halves.
    // If the node count is odd, the first half contains one extra node.
    public static CircularSplit splitCircularList(CNode head) {
        if (head == null) return new CircularSplit(null, null);
        if (head.next == head) return new CircularSplit(head, null);
        CNode slow = head, fast = head;
        while (fast.next != head && fast.next.next != head) {
            slow = slow.next;
            fast = fast.next.next;
        }
        if (fast.next.next == head) fast = fast.next;
        CNode secondHead = slow.next;
        slow.next = head;
        fast.next = secondHead;
        return new CircularSplit(head, secondHead);
    }

    public static void printArray(int[] arr) {
        if (arr == null) { System.out.println("null"); return; }
        for (int value : arr) System.out.print(value + " ");
        System.out.println();
    }
    public static void printSinglyList(SNode head) {
        for (SNode p = head; p != null; p = p.next) System.out.print(p.data + " ");
        System.out.println();
    }
    public static void printDoublyList(DNode head) {
        for (DNode p = head; p != null; p = p.next) System.out.print(p.data + " ");
        System.out.println();
    }
    public static void printCircularList(CNode head) {
        if (head == null) { System.out.println("Empty"); return; }
        CNode p = head;
        do { System.out.print(p.data + " "); p = p.next; } while (p != head);
        System.out.println();
    }

    // Main method: examples to test all even-numbered questions.
    public static void main(String[] args) {
        int[] a1 = {10, 20, 30, 40, 50};
        System.out.print("Q2 - After random removal: "); printArray(removeRandomElement(a1));

        int[] a2 = {1, 2, 3, 4, 5};
        reverseArray(a2);
        System.out.print("Q4 - Reversed array: "); printArray(a2);

        SNode s1 = new SNode(1); s1.next = new SNode(2);
        s1.next.next = new SNode(3); s1.next.next.next = new SNode(4);
        s1.next.next.next.next = new SNode(5);
        SNode rotated = rotateRight(s1, 2);
        System.out.print("Q6 - Rotated list: "); printSinglyList(rotated);
        System.out.println("Q8 - Index of 3: " + indexOf(rotated, 3));

        DNode d1 = new DNode(1); DNode d2 = new DNode(2);
        DNode d3 = new DNode(2); DNode d4 = new DNode(3);
        d1.next = d2; d2.prev = d1; d2.next = d3;
        d3.prev = d2; d3.next = d4; d4.prev = d3;
        DNode unique = removeDuplicates(d1);
        System.out.print("Q10 - After removing duplicates: "); printDoublyList(unique);
        System.out.println("Q12 - Position of 3: " + searchDoublyLinkedList(unique, 3));

        CNode c1 = new CNode(10), c2 = new CNode(20), c3 = new CNode(30), c4 = new CNode(40);
        c1.next = c2; c2.next = c3; c3.next = c4; c4.next = c1;
        CNode afterDelete = deleteCircularAtPosition(c1, 1);
        System.out.print("Q14 - After deleting position 1: "); printCircularList(afterDelete);

        CNode n1 = new CNode(1), n2 = new CNode(2), n3 = new CNode(3);
        CNode n4 = new CNode(4), n5 = new CNode(5);
        n1.next = n2; n2.next = n3; n3.next = n4; n4.next = n5; n5.next = n1;
        CircularSplit halves = splitCircularList(n1);
        System.out.print("Q16 - First half: "); printCircularList(halves.firstHalf);
        System.out.print("Q16 - Second half: "); printCircularList(halves.secondHalf);
    }
}
