public class LogicBuilding {

    static class ListNode {
        public int data;
        public ListNode next;

        ListNode() {
            data = 0;
            next = null;
        }

        ListNode(int x) {
            data = x;
            next = null;
        }

        ListNode(int x, ListNode next) {
            data = x;
            this.next = next;
        }
    }

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        if (l1 == null && l2 == null)
            return null;
        ListNode head1 = l1;
        ListNode head2 = l2;

        ListNode head = new ListNode();
        ListNode temp = head;

        // If length(l1) == length(l2)
        int carry = 0;
        while (head1 != null && head2 != null) {
            int num = head1.data + head2.data + carry;
            int sum = num % 10;
            carry = num / 10;
            ListNode newNode = new ListNode(sum);
            temp.next = newNode;
            temp = temp.next;

            head1 = head1.next;
            head2 = head2.next;
        }
        while (head1 != null) {
            int num = head1.data + carry;
            int sum = num % 10;
            carry = num / 10;
            ListNode newNode = new ListNode(sum);
            temp.next = newNode;
            temp = temp.next;
            head1 = head1.next;
        }
        while (head2 != null) {
            int num = head2.data + carry;
            int sum = num % 10;
            carry = num / 10;
            ListNode newNode = new ListNode(sum);
            temp.next = newNode;
            temp = temp.next;
            head2 = head2.next;
        }
        if (carry != 0) {
            ListNode newNode = new ListNode(carry);
            temp.next = newNode;
            temp = temp.next;
        }
        return head.next;
    }

    public static ListNode oddEvenList(ListNode head) {
        // Extra Space O(N)
        // if(head == null || head.next == null) return head;
        // ListNode oddHead = new ListNode();
        // ListNode evenHead = new ListNode();

        // ListNode odd = oddHead;
        // ListNode even = evenHead;

        // ListNode temp = head;

        // while(temp != null){
        //     odd.next = new ListNode(temp.data);
        //     odd = odd.next;
        //     temp = temp.next;
        //     if(temp == null){
        //         break;
        //     }
        //     even.next = new ListNode(temp.data);
        //     even = even.next;
        //     temp = temp.next;
        // }
        // odd.next = evenHead.next;

        // return oddHead.next;

        // Constant Space O(1)
        if(head == null || head.next == null) return head;
        ListNode odd = head;
        ListNode even = head.next;
        ListNode evenHead = head.next;
        while(even != null && even.next != null) {
            odd.next = even.next;
            odd = odd.next;
 
            even.next = odd.next;
            even = even.next;
        }
 
        odd.next = evenHead;
        return head;
    }

    public static ListNode sortList(ListNode head) {
        if(head == null) return head;

        int zeroes = 0;
        int ones = 0;
        int twos = 0;

        ListNode temp = head;
        while(temp != null){
            if(temp.data == 0){
                zeroes++;
                temp = temp.next;
            }
            else if(temp.data == 1){
                ones++;
                temp = temp.next;
            }
            else{
                twos++;
                temp = temp.next;
            }
        }

        temp = head;
        while(temp != null && zeroes != 0){
            temp.data = 0;
            temp = temp.next;
            zeroes--;
        }
        while(temp != null && ones != 0){
            temp.data = 1;
            temp = temp.next;
            ones--;
        }
        while(temp != null && twos != 0){
            temp.data = 2;
            temp = temp.next;
            twos--;
        }
        return head;
    }

    public static ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null || head.next == null) return null;
 
        int count = 0;
        ListNode temp = head;
 
        while(temp != null){
            temp = temp.next;
            count++;
        }
        temp = head;
        if(count == n){
            temp = temp.next;
            head = temp;
            return head;
        }
        count = count - n;
        while(temp.next != null && count > 1){
            temp = temp.next;
            count--;
        }
        ListNode node = temp.next;
        if(node.next == null){
            temp.next = null;
        }
        else{
            temp.next = temp.next.next;
            node.next = null;
        }
        return head;
    }

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        ListNode temp = head;
        while(temp != null){
            temp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = temp;
        }

        head = prev;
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
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(0);
        head1.next.next = new ListNode(2);
        head1.next.next.next = new ListNode(0);
        head1.next.next.next.next = new ListNode(1);

        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(3);

        // ListNode head = addTwoNumbers(head1, head2);
        // printList(head);

        // ListNode head = oddEvenList(head1);
        // printList(head);

        // ListNode head = sortList(head1);
        // printList(head);

        // ListNode head = removeNthFromEnd(head1, 2);
        // printList(head);

        ListNode head = reverseList(head1);
        printList(head);

    }

}
