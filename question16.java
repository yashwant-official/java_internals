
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

public class question16 {

    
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

    
    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    
    static Node deleteAfterK(Node head, int k) {

        if (head == null) {
            return null;
        }

        
        if (k == 0) {

            Node newHead = head.next;

            if (newHead != null) {
                newHead.prev = null;
            }

            return newHead;
        }

        // Find kth node
        Node temp = head;
        int count = 1;

        while (temp != null && count < k) {
            temp = temp.next;
            count++;
        }

        // Check if kth node or next node doesn't exist
        if (temp == null || temp.next == null) {
            return head;
        }

        // Delete node after kth node
        Node nextNode = temp.next.next;

        temp.next = nextNode;

        if (nextNode != null) {
            nextNode.prev = temp;
        }

        return head;
    }

    public static void main(String[] args) {

        Node head = null;

        // Create linked list
        for (int i = 1; i <= 5; i++) {
            head = insertEnd(head, i * 10);
        }

        System.out.println("Before deletion:");
        printList(head);

        int k = 2;

        head = deleteAfterK(head, k);

        System.out.println("After deletion:");
        printList(head);
    }
}
