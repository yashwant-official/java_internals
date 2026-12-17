
import java.util.*;

class Node {
    int val;
    Node next;
    Node prev;
}

public class question15 {

    static Node insertAfterk(Node head, int k, int x) {

        Node temp = head;
        int count = 0;

       
        while (count < k) {
            temp = temp.next;
            count++;
        }

       
        Node curr = new Node();
        curr.next = null;
        curr.prev = null;
        curr.val = x;

        
        Node nextNode = temp.next;
        Node prevNode = temp;

        
        curr.prev = prevNode;
        curr.next = nextNode;

        if (prevNode != null)
            prevNode.next = curr;

        if (nextNode != null)
            nextNode.prev = curr;

        return head;
    }

    
    static void printForward(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static void printBackward(Node head) {
        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int N = sc.nextInt();

        Node head = null;
        Node tail = null;

        for (int i = 0; i < N; i++) {
            int val = sc.nextInt();

            Node newNode = new Node();
            newNode.val = val;

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                newNode.prev = tail;
                tail = newNode;
            }
        }

        int X = sc.nextInt();
        int P = sc.nextInt();

        head = insertAfterk(head, P, X);

        printForward(head);
        printBackward(head);

        sc.close();
    }
}
