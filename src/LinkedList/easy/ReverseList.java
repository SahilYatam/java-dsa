package LinkedList.easy;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}


class ReverseList {
    public Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;

        while(curr != null){
            Node nxt = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nxt;
        }

        return prev;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);

        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = null;

        ReverseList rL = new ReverseList();
        Node result = rL.reverseList(head);

        Node curr = result;
        while(curr != null){
            System.out.println(curr.data);

            curr = curr.next;
        }


    }

}
