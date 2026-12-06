package StackAndQueue.Implementation;

import LinkedList.SinglyLL.SinglyLinkedList.Node;

public class QueueUsingLL {
    Node start;
    Node end;
    int currSize = 0;

    void push (int x) {
        Node temp = new Node(x);

        if (start == null && end == null) {
            start = temp;
            end = temp;
        } else {
            end.next = temp;
            end = temp;
        }
        currSize++;
    }

    int pop () {
        if (start == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        int el = start.data;
        start = start.next;

        if (start == null) end = null;
        
        currSize--;
        return el;
    }

    int top () {
        if (start == null) {
            System.out.println("Queue is empty");
            return -1;
        }

        return start.data;
    }

    int size () {
        return currSize;
    }
}