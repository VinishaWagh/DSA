import org.w3c.dom.Node;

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

    static class Node {
        int val;
        Node next;
        Node random;

        public Node(int val) {
            this.val = val;
            this.next = null;
            this.random = null;
        }
    }
    public static ListNode reverseKGroup(ListNode head, int k) {
        if(head == null) return null;
        if(head.next == null || k == 1) return head;
        ListNode temp = head;
        ListNode prevNode = head;
        ListNode nextNode = head;

        while(temp != null){
           ListNode kthNode = getKthNode(temp, k);
           if(kthNode == null){
            prevNode.next = temp;
            break;
           }
           nextNode = kthNode.next;
           kthNode.next = null; 
           ListNode newHead = reverse(temp);
           if(temp == head){
            head = newHead;
           }
           else{
            prevNode.next = newHead;
           }
           prevNode = temp;
           temp = nextNode;
        }
        return head;                
    }
    public static ListNode getKthNode(ListNode head, int k){
        while(head != null && k > 1){
            head = head.next;
            k--;
        }
        return head;
    }
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        while(head != null){
            ListNode next = head.next;
            head.next = prev;
            prev = head;
            head = next;
        }
        return prev;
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

    public static ListNode sortList(ListNode head) {
        if (head == null)
            return head;
        ListNode tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        return mergeSort1(head, tail);
    }

    public static ListNode mergeSort1(ListNode head, ListNode tail) {
        if (head == tail)
            return head;

        // Find the size of LL
        int count = findSize(head, tail);
        int middle = (count + 1) / 2;
        ListNode mid = getNode(head, middle);
        ListNode midNext = mid.next;
        mid.next = null;
        ListNode left = mergeSort1(head, mid);
        ListNode right = mergeSort1(midNext, tail);

        return merge(left, right);
    }

    public static ListNode getNode(ListNode head, int mid) {
        while (head.next != null && mid > 1) {
            head = head.next;
            mid--;
        }
        return head;
    }

    public static int findSize(ListNode head, ListNode tail) {
        ListNode temp = head;
        int count = 1;
        while (temp != tail) {
            temp = temp.next;
            count++;
        }
        return count;
    }

    public static ListNode merge(ListNode left, ListNode right) {
        ListNode head = new ListNode();
        ListNode temp = head;

        while (left != null && right != null) {
            if (left.val <= right.val) {
                temp.next = left;
                temp = temp.next;
                left = left.next;
            } else {
                temp.next = right;
                temp = temp.next;
                right = right.next;
            }
        }
        while (left != null) {
            temp.next = left;
            temp = temp.next;
            left = left.next;
        }
        while (right != null) {
            temp.next = right;
            temp = temp.next;
            right = right.next;
        }

        return head.next;
    }

    public static Node copyRandomList(Node head) {
        if (head == null)
            return null;
        Node temp = head;
        Node copyHead = new Node(-1);
        while (temp != null && temp.next != null) {
            Node node = new Node(temp.val);
            node.next = temp.next;
            temp.next = node;
            temp = temp.next.next;
        }
        Node node = new Node(temp.val);
        temp.next = node;

        temp = head;
        Node copyTemp = temp.next;
        while (temp != null && temp.next != null) {
            Node rndmPtr = temp.random;
            if (rndmPtr == null) {
                copyTemp.random = null;
            } else {
                copyTemp.random = rndmPtr.next;
            }
            temp = temp.next.next;
            if (copyTemp.next == null) {
                break;
            }
            copyTemp = copyTemp.next.next;
        }

        temp = head;
        copyTemp = temp.next;
        while (temp != null && temp.next != null) {
            if (temp == head) {
                copyHead.next = copyTemp;
                temp.next = temp.next.next;
                temp = temp.next;
            } else {
                copyTemp.next = temp.next;
                temp.next = temp.next.next;
                copyTemp = copyTemp.next;
                temp = temp.next;
            }
        }
        return copyHead.next;
    }

    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.val + " -> ");
            current = current.next;
        }
        System.out.println("null");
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
        ListNode head = new ListNode(1);
        head.next = new ListNode(4);
        head.next.next = new ListNode(6);
        head.next.next.next = new ListNode(8);
        head.next.next.next.next = new ListNode(9);

        // ListNode headB = new ListNode(3);
        // headB.next = new ListNode(4);
        // headB.next.next = new ListNode(5);

        // ListNode head = new ListNode(3);

        // Main linked list: 3 -> 2 -> 1 -> 4 -> 5
        // head.next = new ListNode(2);
        // head.next.next = new ListNode(1);
        // head.next.next.next = new ListNode(4);
        // head.next.next.next.next = new ListNode(5);

        // Child of 2: 10
        // head.next.child = new ListNode(10);

        // Child of 1: 7 -> 11 -> 12
        // head.next.next.child = new ListNode(7);
        // head.next.next.child.child = new ListNode(11);
        // head.next.next.child.child.child = new ListNode(12);

        // Child of 4: 9
        // head.next.next.next.child = new ListNode(9);

        // Child of 5: 6 -> 8
        // head.next.next.next.next.child = new ListNode(6);
        // head.next.next.next.next.child.child = new ListNode(8);

        // ListNode node = rotateRight(head, 2);
        // printList(node);

        // ListNode node = mergeTwoLists(head, headB);
        // printList(node);

        // ListNode node = flattenLinkedList(head);
        // printList(node);

        // ListNode node = sortList(head);
        // printList(node);

        // Node head = new Node(7);
        // head.next = new Node(13);
        // head.next.next = new Node(11);
        // head.next.next.next = new Node(10);
        // head.next.next.next.next = new Node(1);

        // // Assign random pointers
        // head.random = null;
        // head.next.random = head;
        // head.next.next.random = head.next.next.next.next;
        // head.next.next.next.random = head.next.next;
        // head.next.next.next.next.random = head;

        // Node node = copyRandomList(head);
        // printList(node);

        printList(head);
        ListNode node = reverseKGroup(head, 2);
        printList(node);

    }
}
