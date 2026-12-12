// 876. Middle of the Linked List

package LinkedList.easy;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class MiddleNode {
    public Node middleNode(Node head) {
        Node fast = head;
        Node slow = head;

        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
        }

        return slow;
    }

    public static void main(String[] args) {
        Node head = new Node(1);
        Node node2 = new Node(2);
        Node node3 = new Node(3);
        Node node4 = new Node(4);
        Node node5 = new Node(5);
        Node node6 = new Node(6);

        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = node6;
        node6.next = null;

        MiddleNode mn = new MiddleNode();

        Node result = mn.middleNode(head);

        Node curr = result;
        while(curr != null){
            System.out.println(curr.data);

            curr = curr.next;
        }
    }
}
