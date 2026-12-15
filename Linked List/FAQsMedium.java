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
        if (head == null)
            return null;

        ListNode newHead = reverse(head);
        ListNode newTemp = newHead;

        int carry = 1;
        while (newTemp.next != null) {
            int sum = newTemp.val + carry;
            newTemp.val = sum % 10;
            carry = sum / 10;

            newTemp = newTemp.next;
        }
        int newSum = newTemp.val + carry;
        newTemp.val = newSum % 10;
        carry = newSum / 10;

        if (carry != 0) {
            ListNode newNode = new ListNode(carry);
            newTemp.next = newNode;
        }

        head = reverse(newHead);
        return head;
    }

    public static ListNode reverse(ListNode node) {
        ListNode curr = node;
        ListNode prev = null;
        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }

    public static ListNode middleOfLinkedList(ListNode head) {
        if (head == null || head.next == null)
            return head;

        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public static ListNode deleteMiddle(ListNode head) {
        if (head == null || head.next == null)
            return null;

        ListNode mid = middleOfLinkedList(head);
        ListNode temp = head;
        while (temp.next != mid) {
            temp = temp.next;
        }
        temp.next = mid.next;
        mid.next = null;

        return head;
    }

    public static boolean isPalindrome(ListNode head) {
        if (head == null)
            return false;
        if (head.next == null)
            return true;
        ListNode slow = head;
        ListNode fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode newHead = reverse(slow);
        ListNode start = head;
        ListNode end = newHead;
        while (end.next != null) {
            if (start.val != end.val) {
                reverse(newHead);
                return false;
            }
            start = start.next;
            end = end.next;
        }
        return true;
    }

    public static ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        if (headA == null || headB == null)
            return null;

        ListNode temp1 = headA;
        ListNode temp2 = headB;

        while (temp1 != temp2) {

            if (temp1 == null) {
                temp1 = headB;
            }
            if (temp2 == null) {
                temp2 = headA;
            }

            temp1 = temp1.next;
            temp2 = temp2.next;
        }
        return temp1;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public static boolean hasCycle(ListNode head) {
        if (head == null || head.next == null)
            return false;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static ListNode findStartingPoint(ListNode head) {
        if (head == null || head.next == null)
            return null;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                fast = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                return slow;
            }
        }
        return null;
    }

    public static int findLengthOfLoop(ListNode head) {
        if (head == null || head.next == null)
            return 0;

        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                fast = head;
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }
                int count = 1;
                while (slow.next != fast) {
                    slow = slow.next;
                    count++;
                }
                return count;
            }
        }
        return 0;
    }

    public static void main(String args[]) {
        ListNode head = new ListNode(2);
        head.next = new ListNode(9);
        head.next.next = new ListNode(1);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(2);
        head.next.next.next.next.next = head.next;

        ListNode headB = new ListNode(3);
        headB.next = new ListNode(4);
        headB.next.next = new ListNode(5);
        headB.next.next.next = head.next.next.next;
        headB.next.next.next.next = head.next.next.next.next;

        // printList(head);
        // ListNode node = addOne(head);
        // printList(node);

        // printList(head);
        // ListNode node = middleOfLinkedList(head);
        // System.out.println(node);

        // printList(head);
        // ListNode node = deleteMiddle(head);
        // printList(node);

        // System.out.println(isPalindrome(head));

        // printList(head);
        // printList(headB);
        // ListNode node = getIntersectionNode(head, headB);
        // System.out.println(node.val);

        // printList(head);
        // System.out.println(hasCycle(head));

        // ListNode node = findStartingPoint(head);
        // System.out.println(node.val);

        System.out.println(findLengthOfLoop(head));
    }

}
