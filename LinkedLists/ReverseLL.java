package LinkedLists;

import java.util.LinkedList;

public class ReverseLL {
    public static void main(String[] args) {
        LinkedList<Integer> linkedList = new LinkedList();
        linkedList.add(2);
        linkedList.addFirst(5);
        linkedList.add(5);
        linkedList.add(8);

        System.out.println(linkedList);

        linkedList.reversed();
        System.out.println(linkedList);

    }
//    public ListNode reverseList(ListNode head){
//        ListNode prev = null;
//        ListNode curr = head;
//
//        while(curr != null){
//            next = curr.next;
//            curr.next = prev;
//            prev = curr;
//            curr = next;
//
//        }
//        return prev;
//    }
}
