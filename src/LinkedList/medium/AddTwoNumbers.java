// 2. Add Two Numbers

package LinkedList.medium;

class Node {
    int data;
    Node next;

    Node(){

    }

    Node(int data) {
        this.data = data;
        this.next = null;
    }

    Node(int data, Node next) {
        this.data = data;
        this.next = next;
    }
}

class AddTwoNumbers {
    public Node addTwoNumbers(Node l1, Node l2) {
        Node dummy = new Node();
        Node curr = dummy;

        int carry = 0;
        while(l1 != null || l2 != null || carry != 0){
            int v1 = (l1 != null) ? l1.data : 0;
            int v2 = (l2 != null) ? l2.data : 0;

            // new digit
            int val = v1 + v2 + carry;
            carry = val / 10;
            val = val % 10;
            curr.next = new Node(val);

            // Update pointers
            curr = curr.next;
            l1 = (l1 != null) ? l1.next : null;
            l2 = (l2 != null) ? l2.next : null;
        }

        return dummy.next;
    }

    public static void main(String[] args) {
        Node headL1 = new Node(2);
        Node node2L1 = new Node(4);
        Node node3L1 = new Node(3);

        headL1.next = node2L1;
        node2L1.next = node3L1;
        node3L1.next = null;

        Node headL2 = new Node(5);
        Node node2L2 = new Node(6);
        Node node3L2 = new Node(4);

        headL2.next = node2L2;
        node2L2.next = node3L2;
        node3L2.next = null;

        AddTwoNumbers atn = new AddTwoNumbers();
        Node ans = atn.addTwoNumbers(headL1, headL2);

        Node curr = ans;

        while(curr != null){
            System.out.println(curr.data);
            curr = curr.next;
        }
        // Excepted Output: [7, 0, 8]
    }
}
