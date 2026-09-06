package org.example.iq;

public class MiddleElementLinkedList {

    Node head; // head of list

    static class Node {
        int data;
        Node next;
        Node(int d) {
            data = d;
            next = null;
        }
    }

    // Function to print middle element
    void printMiddle() {
        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;       // move one step
            fast = fast.next.next;  // move two steps
        }

        System.out.println("Middle element is: " + slow.data);
    }

    // Utility function to add a new node at the end
    void append(int new_data) {
        Node new_node = new Node(new_data);
        if (head == null) {
            head = new_node;
            return;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = new_node;
    }


    public static void main(String[] args) {
        MiddleElementLinkedList list = new MiddleElementLinkedList();
        list.append(10);
        list.append(20);
        list.append(30);
        list.append(40);
        list.append(50);

        list.printMiddle(); // Output: 30

    }
}
