import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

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

    public static ListNode arrayToDoublyLinkedList(List<Integer> arr) {
        if(arr.size() == 1) return new ListNode(arr.get(0));
        if(arr.size() == 0) return null;
        ListNode temp = new ListNode();
        ListNode head = temp;
        for(int num : arr){
            ListNode node = new ListNode(num);
            temp.next = node;
            temp = node;
        }
        return head.next;
    }

    public static ListNode deleteTail(ListNode head) {
        if(head == null || head.next == null) return null;

        ListNode temp = head;
        while(temp.next.next != null){
            temp = temp.next;
        }
        ListNode tail = temp;
        tail.prev = null;
        temp.next = null;
        

        return head;
    }

    public static ListNode deleteKthElement(ListNode head, int k) {
        if(head == null || head.next == null) return null;
        ListNode temp = head;
        if(k == 1){
            head = temp.next;
            head.prev = null;
            return head;
        }
        while(temp.next != null && k > 2){
            temp = temp.next;
            k--;
        }
        ListNode delNode = temp.next;
        if(delNode.next == null){
            temp.next = null;
            delNode.prev = null;
            return head;
        }
        else{
            temp.next = delNode.next;
            delNode.next.prev = temp;
            delNode.prev = null;
            delNode.next = null;
        }
        return head;
    }

     public static void deleteGivenNode(ListNode node) {
        if(node.next == null){
            node.prev.next = null;
            node.prev = null;
            return;
        }
        node.prev.next = node.next;
        node.next.prev = node.prev;
        node.prev = null;
        node.next = null;
        return;
    }

    public static ListNode insertBeforeHead(ListNode head, int data) {
        if(head == null) return new ListNode(data);
        ListNode node = new ListNode(data);
        node.next = head;
        head.prev = node;
        head = node;
        return head;

    } 

    public static ListNode insertBeforeTail(ListNode head, int X) {
        if(head == null) return new ListNode(X);
        ListNode newNode = new ListNode(X);
        if(head.next == null){
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            return head;
        }
        
        ListNode temp = head;
        while(temp.next != null){
            temp = temp.next;
        }
        
        newNode.prev = temp.prev;
        temp.prev.next = newNode;
        newNode.next = temp;
        temp.prev = newNode;

        return head;
    }

    public static ListNode insertBeforeKthPosition(ListNode head, int X, int K) {
        ListNode newNode = new ListNode(X);
        if(head == null) return newNode;

        if(K == 1){
            newNode.next = head;
            head.prev = newNode;
            head = newNode;
            return head;
        }

        ListNode temp = head;
        while(temp.next != null && K > 1){
            temp = temp.next;
            K--;
        }
        newNode.prev = temp.prev;
        temp.prev.next = newNode;
        newNode.next = temp;
        temp.prev = newNode;
        return head;
    }

    public static void insertBeforeGivenNode(ListNode node, int X) {
        ListNode newNode = new ListNode(X);
        newNode.prev = node.prev;
        node.prev.next = newNode;
        newNode.next = node;
        node.prev = newNode;
        return;
    }
    
    public static ListNode deleteHead(ListNode head) {
        if(head == null || head.next == null) return null;
        ListNode temp = head;
        head = temp.next;
        head.prev = null;
        return head;
    }

    public static ListNode reverseDLL(ListNode head) {
        if(head == null || head.next == null) return head;
        ListNode prev = null;
        ListNode temp = head;
        while(temp != null){
            ListNode next = temp.next;
            temp.next = prev;
            prev = temp;
            temp = next;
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

        // ListNode node = delPos(head, 2);
        // printList(node);

        // List<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4));
        // ListNode node = arrayToDoublyLinkedList(arr);
        // printList(node);

        // ListNode node = deleteTail(head);
        // printList(node);

        // ListNode node = deleteKthElement(head, 2);
        // printList(node);

        // ListNode node = head.next.next;
        // deleteGivenNode(node);
        // printList(head);

        // ListNode node = insertBeforeHead(head, 2);
        // printList(node);

        // ListNode node = insertBeforeTail(head, 2);
        // printList(node);

        // ListNode node = insertBeforeKthPosition(head, 2, 5);
        // printList(node);

        // ListNode node = head.next.next;
        // insertBeforeGivenNode(node, 5);
        // printList(head);

        // ListNode node = deleteHead(head);
        // printList(node);
        
        ListNode node = reverseDLL(head);
        printList(node);

    }
}
