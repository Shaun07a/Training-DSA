import java.util.*;

class Node {

    int data;
    Node next;

    Node(int data) {
        this.data = data;
    }
}

public class PalindromeLL {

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

    static boolean palindrome(Node head) {

        ArrayList<Integer> list = new ArrayList<>();

        Node temp = head;

        while (temp != null) {
            list.add(temp.data);
            temp = temp.next;
        }

        int i = 0;
        int j = list.size() - 1;

        while (i < j) {

            if (!list.get(i).equals(list.get(j)))
                return false;

            i++;
            j--;
        }

        return true;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        Node head = null;

        for (int i = 0; i < n; i++)
            head = insert(head, sc.nextInt());

        if (palindrome(head))
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");
    }
}