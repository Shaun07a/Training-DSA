import java.util.*;

class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class RotateLL {

    static Node insert(Node head, int data) {

        Node node = new Node(data);

        if (head == null)
            return node;

        Node temp = head;

        while (temp.next != null)
            temp = temp.next;

        temp.next = node;

        return head;
    }

    static Node rotate(Node head, int k) {

        if (head == null || head.next == null || k == 0)
            return head;

        Node temp = head;
        int len = 1;

        while (temp.next != null) {
            temp = temp.next;
            len++;
        }

        temp.next = head;

        k = k % len;

        int steps = len - k;

        Node newTail = head;

        for (int i = 1; i < steps; i++)
            newTail = newTail.next;

        Node newHead = newTail.next;

        newTail.next = null;

        return newHead;
    }

    static void print(Node head) {

        while (head != null) {

            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;

        for (int i = 0; i < n; i++)
            head = insert(head, sc.nextInt());

        int k = sc.nextInt();

        head = rotate(head, k);

        print(head);
    }
}