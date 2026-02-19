package LinkedLists;

public class CreateLL {
    public static void main(String[] args) {

        Node<Integer> head = new Node<>(1);
        Node<Integer> n1 = new Node<>(2);
        Node<Integer> n2 = new Node<>(3);
        Node<Integer> n3 = new Node<>(4);
        Node<Integer> n4 = new Node<>(5);

        head.next = n1;
        n1.next = n2;
        n2.next = n3;
        n3.next = n4;

        printLinkedList(head);


    }
    public static void printLinkedList( Node <Integer> head){
        Node<Integer> temp = head;
        while (temp != null) {
            System.out.print(temp.val + "-> ");
            temp = temp.next;

        }
        System.out.println("null");
    }

}
class Node <E>{

    E val;
    Node <E> next;

    public Node(E val) {
        this.val = val;
        this.next = null;
    }


}
