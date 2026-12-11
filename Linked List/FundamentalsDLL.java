import org.w3c.dom.Node;

class ListNode {
    public int data;
    public ListNode prev;
    public ListNode next;

    public ListNode() {
        this(0, null, null);
    }

    public ListNode(int data) {
        this(data, null, null);
    }

    public ListNode(int data, ListNode prev, ListNode next) {
        this.data = data;
        this.prev = prev;
        this.next = next;
    }
}

public class FundamentalsDLL {

    public static ListNode insertAtPos(ListNode head, int p, int x) {
        if (head == null)
            return new ListNode(x);

        ListNode temp = head;
        ListNode node = new ListNode(x);
        if (head.next == null && p == 0) {
            head.next = node;
            node.next = null;
            node.prev = head;
            return head;
        }
        while (temp.next != null && p > 0) {
            temp = temp.next;
            p--;
        }
        // insert at head(after)
        if (temp.next == null) {
            temp.next = node;
            node.prev = temp;
            node.next = null;
        }
        node.next = temp.next;
        temp.next.prev = node;
        temp.next = node;
        node.prev = temp;

        return head;
    }

    public static ListNode delPos(ListNode head, int k) {
        if (head == null || head.next == null)
            return null;
        ListNode temp = head;
        if (k == 1) {
            head = temp.next;
            head.prev = null;
            return head;
        }
        while (temp != null && k > 1) {
            temp = temp.next;
            k--;
        }
        if (temp == null) {
            return head;
        }
        if (temp.next == null) {
            temp.prev.next = null;
        } else {
            temp.prev.next = temp.next;
            temp.next.prev = temp.prev;
        }
        return head;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        ListNode head = new ListNode(5);

        head.next = new ListNode(4);
        head.next.prev = head;

        head.next.next = new ListNode(3);
        head.next.next.prev = head.next;

        head.next.next.next = new ListNode(1);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new ListNode(0);
        head.next.next.next.next.prev = head.next.next.next;

        // ListNode node = insertAtPos(head, 2, 6);
        // printList(node);

        ListNode node = delPos(head, 2);
        printList(node);
    }
}
