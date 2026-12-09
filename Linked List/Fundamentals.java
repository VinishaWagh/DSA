import java.util.*;

import org.w3c.dom.Node;
class ListNode{
    public int data;
    public ListNode next;
    ListNode() { data = 0; next = null; }
    ListNode(int x) { data = x; next = null; }
    ListNode(int x, ListNode next) { data = x; this.next = next; }
}
public class Fundamentals {

    public static List<Integer> LLTraversal(ListNode head) {
        List<Integer> list = new ArrayList<>();
        ListNode temp = head;
        while(temp != null){
            list.add(temp.data);
            temp = temp.next;
        }
        return list;
    }

    public static List<Integer> LLTraversalDelete(ListNode head, int val) {
        List<Integer> list = new ArrayList<>();
        while (head != null && head.data == val) {
            head = head.next;
        }
        if(head == null){
            return list;
        }
        ListNode temp = head;
        while(temp.next != null){
            if(temp.next != null){
                if(temp.next.data == val){
                    temp.next = temp.next.next;
                } else{
                    list.add(temp.data);
                    temp = temp.next;
                }
            }
        }
        return list;
    }
    public static ListNode deleteHead(ListNode head) {
        if(head == null || head.next == null){
            return null;
        }
        ListNode temp = head;
        head = temp.next;
        temp.next = head;
        return head;

    }

    public static ListNode deleteTail(ListNode head) {
        if(head == null || head.next == null){
            return null;
        }

        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        ListNode tail = head;
        while(tail.next != temp){
            tail = tail.next;
        }
        tail.next = null;

        return head;
    }

    public static ListNode deleteKthNode(ListNode head, int k) {
        int counter = 1;
        if(head == null || head.next == null){
            return null;
        }
        ListNode temp = head;
        if(k == 1){
            head = temp.next;
            temp.next = head;
            return head;
        }        
        while(temp.next != null && counter < k-1){
            ListNode node = temp.next;
            if(node.next == null){
                temp.next = null;
                return head;
            }
            temp = temp.next;
            counter++;
        }
        ListNode node = temp.next;
        temp.next = node.next;
        
        return head;
    }

    public static ListNode deleteNodeWithValueX(ListNode head, int X) {
        if(head == null){
            return null;
        }
        ListNode temp = head;
        if(head.data == X){
            head = temp.next;
            temp.next = head;
            return head;
        }        
        while(temp.next != null){
            ListNode node = temp.next;
            if(node.data == X){
                if(node.next == null){
                    temp.next = null;
                    return head;
                }
                else{
                    temp.next = node.next;
                }
            }
            temp = temp.next;
        }
        return head;
    }

    public static ListNode insertAtHead(ListNode head, int X) {
        ListNode node = new ListNode();
        node.data = X;
        if(head == null){
            head = node;
        }
        else{
            node.next = head;
            head = node;
        }
        return head; 
    }

    public static ListNode insertAtTail(ListNode head, int X) {
        ListNode node = new ListNode();
        node.data = X;
        if(head == null){
            head = node;
        }
        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        temp.next = node;
        node.next = null;

        return head;
    }

    public static ListNode insertAtKthPosition(ListNode head, int X, int K) {
        ListNode node = new ListNode();
        node.data = X;
        if(head == null){
            head = node;
            return head;
        }
        int counter = 1;
        ListNode temp = head;
        if(K == 1 && head != null){
            head = node;
            node.next = temp;
            return head;
        }
        while(temp.next != null && counter < K-1){
            ListNode curr = temp.next;
            if(curr.next == null && counter+1 == K){
                temp.next = node;
                node.next = curr;
            }
            temp = temp.next;
            counter++;
        }
        node.next = temp.next;
        temp.next = node;
        return head;
    }

    public static ListNode insertBeforeX(ListNode head, int X, int val) {
        if(head == null){
            return null;
        }
        ListNode temp = head;
        ListNode node = new ListNode();
        node.data = val;
        if(head.data == X){
            head = node;
            node.next = temp;
            return head;
        }
        while(temp.next != null){
            ListNode temp2 = temp.next;
            if(temp2.data == X){
                temp.next = node;
                node.next = temp2;
            }
            temp = temp.next;
        }
        return head;
    }

    public static int getLength(ListNode head) {
        if(head == null){
            return 0;
        }
        ListNode temp = head;
        int counter = 1;
        while(temp != null){
            temp = temp.next;
            counter++;
        }
        return counter;
    }

    public static boolean searchKey(ListNode head, int key) {
        if(head == null) return false;
        ListNode temp = head;
        while(temp != null){
            if(temp.data == key) return true;
            temp = temp.next;
        }
        return false;
    }

    public static void printList(ListNode head) {
        ListNode current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }
    public static void main(String args[]){
        ListNode head = new ListNode(5);
        head.next = new ListNode(4);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(1);
        head.next.next.next.next = new ListNode(0);

        // List<Integer> result = LLTraversal(head);
        // System.out.println(result);

        // List<Integer> result = LLTraversalDelete(head, 4);
        // System.out.println(result);

        // ListNode node = deleteHead(head);
        // printList(node);

        // ListNode node = deleteTail(head);
        // printList(node);

        // ListNode node = deleteKthNode(head, 2);
        // printList(node);

        // ListNode node = deleteNodeWithValueX(head, 2);
        // printList(node);

        // ListNode node = insertAtHead(head, 2);
        // printList(node);

        // ListNode node = insertAtTail(head, 2);
        // printList(node);

        // ListNode node = insertAtKthPosition(head, 2, 4);
        // printList(node);

        // ListNode node = insertBeforeX(head, 2, 4);
        // printList(node);

        // System.out.println(getLength(head));

        // System.out.println(searchKey(head, 3));

    }
}
