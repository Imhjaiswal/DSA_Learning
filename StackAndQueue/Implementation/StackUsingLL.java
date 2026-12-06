package StackAndQueue.Implementation;

import LinkedList.SinglyLL.SinglyLinkedList.Node;

public class StackUsingLL {
    Node top;
    int currSize = 0;

    void push (int x) {
        Node temp = new Node(x);
        temp.next = top;
        top = temp;
        currSize++;
    }

    int pop () {
        if (top == null) {
            System.out.println("Stack Underflow");
            return -1;
        }

        int el = top.data;
        top = top.next;
        currSize--;

        return el;
    }

    int top () {
        if (top == null) {
            System.out.println("Stack is empty");
            return -1;
        }
        return top.data;
    }

    int size () {
        return currSize;
    }
}