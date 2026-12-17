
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

public class question17 {

    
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

    
    static boolean checkPal(Node head) {

        
        if (head == null || head.next == null) {
            return true;
        }

        
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }

       
        Node left = head;
        Node right = tail;

        while (left != right && left.prev != right) {

            if (left.val != right.val) {
                return false;
            }

            left = left.next;
            right = right.prev;
        }

        return true;
    }

    
    static void printList(Node head) {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }

        System.out.println("null");
    }

    public static void main(String[] args) {

        Node head = null;

        int[] arr = {10, 20, 30, 20, 10};

        
        for (int i = 0; i < arr.length; i++) {
            head = insertEnd(head, arr[i]);
        }

        System.out.println("Doubly Linked List:");
        printList(head);

       
        if (checkPal(head)) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a Palindrome");
        }
    }
}

