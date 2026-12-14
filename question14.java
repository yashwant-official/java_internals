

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

public class question14{

    static Node insertEnd(Node head) {

        
        Node newNode = new Node(999);

        
        if (head == null) {
            head = newNode;
            return head;
        }

        
        Node tail = head;

        while (tail.next != null) {
            tail = tail.next;
        }

        
        tail.next = newNode;
        newNode.prev = tail;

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

    public static void main(String[] args) {

        Node head = null;
        Node prev = null;

        int n = 5;

       
        for (int i = 1; i <= n; i++) {

            Node newNode = new Node(i * 10);

            if (head == null) {
                head = newNode;
            } else {
                prev.next = newNode;
                newNode.prev = prev;
            }

            prev = newNode;
        }

        System.out.println("Before insertion:");
        printForward(head);

        head = insertEnd(head);

        System.out.println("After insertion:");
        printForward(head);
    }
}
