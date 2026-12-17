// 19. Remove Nth Node From End of List

package LinkedList.medium;

class Node{
    int data;
    Node next;

    Node(int data){
        this.data = data;
        this.next = null;
    }
}

class RemoveNthFromEnd {
    public Node removeNthFromEnd(Node head, int n) {
        Node dummy = new Node(0);
        dummy.next = head;

        Node left = dummy;
        Node right = head;

        while(n > 0 && right != null){
            right = right.next;
            n -= 1;
        }

        while(right != null){
            left = left.next;
            right = right.next;
        }

        // Delete the node by pointing to Nth next node
        left.next = left.next.next;

        return dummy.next;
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

        int n = 2;

        RemoveNthFromEnd rnfe = new RemoveNthFromEnd();
        Node result = rnfe.removeNthFromEnd(head, n);

        Node curr = result;

        while(curr != null){
            System.out.println(curr.data);
            curr = curr.next;
        }

    }
    
}
