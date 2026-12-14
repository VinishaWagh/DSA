public class FAQsMedium {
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

    public static ListNode addOne(ListNode head) {
        if(head == null) return null;

        ListNode newHead = reverse(head);
        ListNode newTemp = newHead;

        int carry = 1;
        while(newTemp.next!= null){
            int sum = newTemp.val + carry;
            newTemp.val = sum%10;
            carry = sum/10;

            newTemp = newTemp.next;
        }
        int newSum = newTemp.val + carry;
        newTemp.val = newSum%10;
        carry = newSum/10;
                
        if(carry != 0){
            ListNode newNode = new ListNode(carry);
            newTemp.next = newNode;
        }

        head = reverse(newHead);
        return head;
    }
    public static ListNode reverse(ListNode node){
        ListNode curr = node;
        ListNode prev = null;
        while(curr != null){
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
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
        ListNode head = new ListNode(9);
        head.next = new ListNode(9);
        head.next.next = new ListNode(9);
        head.next.next.next = new ListNode(9);
        head.next.next.next.next = new ListNode(9);

        printList(head);
        ListNode node = addOne(head);
        printList(node);
    }

}
