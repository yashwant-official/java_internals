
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

public class question12 {

    static void printBackward(Node head) {

        Node tail = head;

        
        while (tail.next != null) {
            tail = tail.next;
        }

        
        Node temp = tail;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.prev;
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

        printBackward(head);
    }
}
