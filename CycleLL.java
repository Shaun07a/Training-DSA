import java.util.*;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class CycleLL {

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

    static boolean hasCycle(Node head) {

        Node slow = head;
        Node fast = head;

        while (fast != null && fast.next != null) {

            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast)
                return true;
        }

        return false;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;

        ArrayList<Node> list = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int x = sc.nextInt();
            head = insert(head, x);
        }

        Node temp = head;
        while (temp != null) {
            list.add(temp);
            temp = temp.next;
        }

        int pos = sc.nextInt(); // -1 means no cycle

        if (pos != -1) {
            list.get(n - 1).next = list.get(pos);
        }

        if (hasCycle(head))
            System.out.println("Cycle Present");
        else
            System.out.println("No Cycle");
    }
}