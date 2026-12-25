package assignment_1;

import java.util.Arrays;

public class Main {

    // ===================== NODE CLASSES =====================

    // Node for Singly & Circular Linked Lists
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // Node for Doubly Linked List
    static class DNode {
        int data;
        DNode prev, next;
        DNode(int data) {
            this.data = data;
            this.prev = this.next = null;
        }
    }

    // ===================== ODD QUESTIONS SOLUTIONS =====================

    // Question 1: Write a program to clone an array
    public static int[] cloneArray(int[] original) {
        return original.clone();
    }

    // Question 3: Write a program in Java to remove a specific element from an array
    public static int[] removeElement(int[] arr, int target) {
        int count = 0;
        for (int num : arr) {
            if (num != target) count++;
        }
        int[] result = new int[count];
        int index = 0;
        for (int num : arr) {
            if (num != target) {
                result[index++] = num;
            }
        }
        return result;
    }

    // Question 5: Write a function to concatenate two linked lists
    public static Node concatenateLists(Node head1, Node head2) {
        if (head1 == null) return head2;
        Node temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head2;
        return head1;
    }

    // Question 7: Write a function to search for element in singly linked list and return its position
    // (Returns 0-based index, or -1 if not found)
    public static int searchSingly(Node head, int target) {
        Node temp = head;
        int pos = 0;
        while (temp != null) {
            if (temp.data == target) return pos;
            temp = temp.next;
            pos++;
        }
        return -1;
    }

    // Question 9: Write a function to remove at specific position from singly linked list
    public static Node removeAtPosition(Node head, int pos) {
        if (head == null) return null;
        if (pos == 0) return head.next;

        Node temp = head;
        for (int i = 0; temp != null && i < pos - 1; i++) {
            temp = temp.next;
        }
        if (temp == null || temp.next == null) return head;

        temp.next = temp.next.next;
        return head;
    }

    // Question 11: Write a function to traverse a doubly linked list in reverse and print all elements
    public static void printDoublyReverse(DNode head) {
        if (head == null) return;
        DNode temp = head;
        // Move to the last node
        while (temp.next != null) {
            temp = temp.next;
        }
        // Traverse backwards
        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    // Question 13: Write a function to insert a node at a specific position in a circular linked list
    public static Node insertCircular(Node head, int data, int pos) {
        Node newNode = new Node(data);
        if (head == null) {
            newNode.next = newNode;
            return newNode;
        }
        if (pos == 0) {
            Node temp = head;
            while (temp.next != head) {
                temp = temp.next;
            }
            newNode.next = head;
            temp.next = newNode;
            return newNode; // New head
        }
        Node temp = head;
        for (int i = 0; i < pos - 1 && temp.next != head; i++) {
            temp = temp.next;
        }
        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }

    // Question 15: Write a function to search for an element in a circular linked list
    public static int searchCircular(Node head, int target) {
        if (head == null) return -1;
        Node temp = head;
        int pos = 0;
        do {
            if (temp.data == target) return pos;
            temp = temp.next;
            pos++;
        } while (temp != head);
        return -1;
    }

    // ===================== HELPER & MAIN METHOD =====================

    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Test Q1
        int[] arr = {10, 20, 30, 40};
        System.out.println("Q1 Cloned Array: " + Arrays.toString(cloneArray(arr)));

        // Test Q3
        System.out.println("Q3 Array after removing 20: " + Arrays.toString(removeElement(arr, 20)));

        // Test Q5
        Node list1 = new Node(1); list1.next = new Node(2);
        Node list2 = new Node(3); list2.next = new Node(4);
        Node merged = concatenateLists(list1, list2);
        System.out.print("Q5 Concatenated List: ");
        printList(merged);

        // Test Q7
        System.out.println("Q7 Position of 3 in SLL: " + searchSingly(merged, 3));

        // Test Q9
        merged = removeAtPosition(merged, 1);
        System.out.print("Q9 After removing pos 1: ");
        printList(merged);

        // Test Q11
        DNode d1 = new DNode(10); DNode d2 = new DNode(20); DNode d3 = new DNode(30);
        d1.next = d2; d2.prev = d1; d2.next = d3; d3.prev = d2;
        System.out.print("Q11 DLL Reverse: ");
        printDoublyReverse(d1);

        // Test Q13
        Node cHead = new Node(100); cHead.next = cHead;
        cHead = insertCircular(cHead, 200, 1);
        cHead = insertCircular(cHead, 50, 0);

        // Test Q15
        System.out.println("Q15 Position of 200 in CLL: " + searchCircular(cHead, 200));
    }
}
