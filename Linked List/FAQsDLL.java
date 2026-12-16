public class FAQsDLL {
    static class ListNode {
        int val;
        ListNode next;
        ListNode prev;

        ListNode() {
            val = 0;
            next = null;
            prev = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
            prev = null;
        }

        ListNode(int data1, ListNode next1, ListNode prev1) {
            val = data1;
            next = next1;
            prev = prev1;
        }
    }

    public static ListNode deleteAllOccurrences(ListNode head, int target) {
        if(head == null) return null;
        if(head.next == null && head.val == target) return null;

        ListNode temp = head;
        while(temp != null){
            if(temp.val == target){
                ListNode delNode = temp;
                //if single node is at head
                if(delNode.prev == null && delNode.next == null){
                    return null;
                }
                // if node is at head
                if(delNode.prev == null){
                    head = delNode.next;
                    delNode.next.prev = null;
                    delNode.next = null;
                    temp = head;
                }
                // if node is at tail
                else if(delNode.next == null){
                    delNode.prev.next = null;
                    delNode.prev = null;
                    
                    return head;
                }
                // if node is in between
                else{
                    delNode.prev.next = delNode.next;
                    delNode.next.prev = delNode.prev;
                    temp = delNode.next;
                    delNode.next = null;
                    delNode.prev = null;  
                }
            }
            else{
                temp = temp.next;
            }
        }
        return head;
    }

    public static ListNode removeDuplicates(ListNode head) {
        if(head == null || head.next == null) return head;
        
        ListNode temp = head.next;
        while(temp != null){
            if(temp.prev.val == temp.val){
                ListNode delNode = temp;
                if(delNode.next == null){
                    delNode.prev.next = null;
                    delNode.prev = null;
                    return head;
                }
                else{
                    delNode.prev.next = delNode.next;
                    delNode.next.prev = delNode.prev;
                    temp = delNode.next;
                    delNode.next = null;
                    delNode.prev = null;
                }
            }
            else{
                temp = temp.next;
            }
        }
        return head;
    }

    public static void printList(ListNode head) {
        ListNode current = head;

        while (current != null) {
            System.out.print(current.val + " <-> ");
            current = current.next;
        }

        System.out.println("null");
    }

    public static void main(String args[]){
        ListNode head = new ListNode(5);

        head.next = new ListNode(5);
        head.next.prev = head;

        head.next.next = new ListNode(5);
        head.next.next.prev = head.next;

        head.next.next.next = new ListNode(1);
        head.next.next.next.prev = head.next.next;

        head.next.next.next.next = new ListNode(4);
        head.next.next.next.next.prev = head.next.next.next;

        // printList(head);
        // ListNode node = deleteAllOccurrences(head, 5);
        // printList(node);

        // printList(head);
        // ListNode node = deleteAllOccurrences(head, 5);
        // printList(node);

        printList(head);
        ListNode node = removeDuplicates(head);
        printList(node);
    }
}
