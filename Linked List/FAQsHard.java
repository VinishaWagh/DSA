public class FAQsHard {
    static class ListNode {
        int val;
        ListNode next;
        ListNode child;

        ListNode() {
            val = 0;
            next = null;
            child = null;
        }

        ListNode(int data1) {
            val = data1;
            next = null;
            child = null;
        }

        ListNode(int data1, ListNode next1, ListNode next2) {
            val = data1;
            next = next1;
            child = next2;
        }
    }

    public static ListNode rotateRight(ListNode head, int k) {
        if (head == null)
            return null;
        if (head.next == null || k == 0)
            return head;

        ListNode temp = head;
        int count = 1;
        while (temp.next != null) {
            temp = temp.next;
            count++;
        }
        k = k % count;
        int idx = count - k;
        ListNode newTemp = head;
        while (newTemp.next != null && idx > 1) {
            newTemp = newTemp.next;
            idx--;
        }
        temp.next = head;
        head = newTemp.next;
        newTemp.next = null;

        return head;
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null)
            return null;

        ListNode temp1 = list1;
        ListNode temp2 = list2;
        ListNode head = new ListNode();
        ListNode temp = head;

        while (temp1 != null && temp2 != null) {
            if (temp1.val == temp2.val) {
                temp.next = new ListNode(temp1.val);
                temp = temp.next;
                temp1 = temp1.next;
                temp.next = new ListNode(temp2.val);
                temp = temp.next;
                temp2 = temp2.next;
            }
            if (temp1.val < temp2.val) {
                temp.next = new ListNode(temp1.val);
                temp1 = temp1.next;
                temp = temp.next;
            } else {
                temp.next = new ListNode(temp2.val);
                temp2 = temp2.next;
                temp = temp.next;
            }
        }
        while (temp1 != null) {
            temp.next = new ListNode(temp1.val);
            temp1 = temp1.next;
            temp = temp.next;
        }
        while (temp2 != null) {
            temp.next = new ListNode(temp2.val);
            temp2 = temp2.next;
            temp = temp.next;
        }

        return head.next;
    }

    public static ListNode flattenLinkedList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode currList = flattenLinkedList(head.next);
        return mergeSort(head, currList);
    }

    public static ListNode mergeSort(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null)
            return null;

        ListNode newHead = new ListNode();
        ListNode temp = newHead;

        while (list1 != null && list2 != null) {
            if (list1.val == list2.val) {
                temp.child = new ListNode(list1.val);
                temp = temp.child;
                list1 = list1.child;
                temp.child = new ListNode(list2.val);
                temp = temp.child;
                list2 = list2.child;
            } else if (list1.val < list2.val) {
                temp.child = new ListNode(list1.val);
                temp = temp.child;
                list1 = list1.child;
            } else {
                temp.child = new ListNode(list2.val);
                temp = temp.child;
                list2 = list2.child;
            }
        }

        while (list1 != null) {
            temp.child = new ListNode(list1.val);
            temp = temp.child;
            list1 = list1.child;
        }

        while (list2 != null) {
            temp.child = new ListNode(list2.val);
            temp = temp.child;
            list2 = list2.child;
        }

        return newHead.child;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.child;
        }
        System.out.println("null");
    }

    public static void main(String args[]) {
        // ListNode head = new ListNode(1);
        // head.next = new ListNode(4);
        // head.next.next = new ListNode(6);
        // head.next.next.next = new ListNode(8);
        // head.next.next.next.next = new ListNode(9);

        // ListNode headB = new ListNode(3);
        // headB.next = new ListNode(4);
        // headB.next.next = new ListNode(5);

        ListNode head = new ListNode(3);

        // Main linked list: 3 -> 2 -> 1 -> 4 -> 5
        head.next = new ListNode(2);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        // Child of 2: 10
        head.next.child = new ListNode(10);

        // Child of 1: 7 -> 11 -> 12
        head.next.next.child = new ListNode(7);
        head.next.next.child.child = new ListNode(11);
        head.next.next.child.child.child = new ListNode(12);

        // Child of 4: 9
        head.next.next.next.child = new ListNode(9);

        // Child of 5: 6 -> 8
        head.next.next.next.next.child = new ListNode(6);
        head.next.next.next.next.child.child = new ListNode(8);

        // ListNode node = rotateRight(head, 2);
        // printList(node);

        // ListNode node = mergeTwoLists(head, headB);
        // printList(node);

        ListNode node = flattenLinkedList(head);
        printList(node);

    }
}
