package com.example;

/**
 * A simple singly linked list built from scratch.
 * Each node stores data and a reference to the next node (no random access by index).
 */
public class LinkedListExample {

    /** Node holds one value and a link to the next node. */
    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    /** Singly linked list: traversal starts at head only. */
    static class SinglyLinkedList {
        private Node head;

        /** Append a new value at the tail of the list. */
        public void addLast(int value) {
            Node newNode = new Node(value);
            if (head == null) {
                head = newNode;
                return;
            }
            Node current = head;
            while (current.next != null) {
                current = current.next;
            }
            current.next = newNode;
        }

        /** Print all values from head to tail. */
        public void printList() {
            Node current = head;
            while (current != null) {
                System.out.print(current.data);
                if (current.next != null) {
                    System.out.print(" -> ");
                }
                current = current.next;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.addLast(10);
        list.addLast(20);
        list.addLast(30);

        System.out.println("Linked list (head to tail):");
        list.printList();
    }
}
