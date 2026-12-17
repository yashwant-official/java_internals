

import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;

    Node(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}

public class question18 {

  
    static Node insertEnd(Node head, int val) {

        Node newNode = new Node(val);

        if (head == null) {
            return newNode;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;

        return head;
    }

    
    static void printForward(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    
    static Node reverseDLL(Node head) {

        Node curr = head;
        Node prevNode = null;

        while (curr != null) {

            if (curr.next == null) {
                head = curr;
            }

           
            Node nextNode = curr.next;

          
            curr.next = prevNode;
            curr.prev = nextNode;

            
            prevNode = curr;
            curr = nextNode;
        }

        return head;
    }

    public static void main(String[] args) {

        Node head = null;

        
        for (int i = 1; i <= 5; i++) {
            head = insertEnd(head, i * 10);
        }

        System.out.println("Before reversing:");
        printForward(head);

        head = reverseDLL(head);

        System.out.println("After reversing:");
        printForward(head);
    }
}
