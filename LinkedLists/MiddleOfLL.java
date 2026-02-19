package LinkedLists;

import java.util.LinkedList;

public class MiddleOfLL {

    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }


    public static void  main (String args[]){
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);

        int result = middleNode(head);
        System.out.println(result);
    }


    public static int middleNode(ListNode head){

        ListNode fast = head;
        ListNode slow = head;

        if(head == null){
            return -1;
        }

        while (fast != null && fast.next != null ){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow.val;

    }
}
