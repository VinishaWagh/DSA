public class FAQsHard {
    static class ListNode {
        int val;
        ListNode next;

        ListNode() {
            val = 0;
            next = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
        }

        ListNode(int data1, ListNode next1) {
            val = data1;
            next = next1;
        }
    }

    public static ListNode rotateRight(ListNode head, int k) {
        if(head == null) return null;
        if(head.next == null || k == 0) return head;

        ListNode temp = head;
        int count = 1;
        while(temp.next != null){
            temp = temp.next;
            count++;
        }
        k = k%count;
        int idx = count-k;
        ListNode newTemp = head;
        while(newTemp.next != null && idx > 1){
            newTemp = newTemp.next;
            idx--;
        }
        temp.next = head;
        head = newTemp.next;
        newTemp.next = null;

        return head;
    }   

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        ListNode head = new ListNode(2);
        head.next = new ListNode(9);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(2);

        ListNode headB = new ListNode(3);
        headB.next = new ListNode(4);
        headB.next.next = new ListNode(5);

        ListNode node = rotateRight(head, 2);
        printList(node);
    }
}
