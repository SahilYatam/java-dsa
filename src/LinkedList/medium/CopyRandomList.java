// 138. Copy List with Random Pointer

package LinkedList.medium;

import java.util.*;

class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

class CopyRandomList {
    public Node copyRandomList(Node head) {
        Map<Node, Node> copy = new HashMap<>();

        Node curr = head;

        while(curr != null){
            copy.put(curr, new Node(curr.val));

            curr = curr.next;
        }

        curr = head;

        while(curr != null){
            Node clone = copy.get(curr);
            clone.next = copy.get(curr.next);
            clone.random = copy.get(curr.random);
            curr = curr.next;
        }

        return copy.get(head);
    }
    
    public static void main(String[] args) {
        Node head = new Node(7);
        Node node2 = new Node(13);
        Node node3 = new Node(11);
        Node node4 = new Node(10);
        Node node5 = new Node(1);

        // Connect next pointers
        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = null;

        // Connect random pointers
        head.random = null;
        node2.random = head;   // 13 → 7
        node3.random = node5;  // 11 → 1
        node4.random = node3;  // 10 → 11
        node5.random = head;   // 1 → 7

        CopyRandomList crl = new CopyRandomList();

        Node ans = crl.copyRandomList(head);

        // Print copied linked list
        Node curr = ans;

        while (curr != null) {
            System.out.println("Value: " + curr.val);

            System.out.println("Random: " +
                    (curr.random == null ? "null" : curr.random.val));

            curr = curr.next;
        }
    }
}
