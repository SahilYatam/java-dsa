// 143. Reorder List

package LinkedList.medium;

class ListNode {
    int data;
    ListNode next;

    ListNode(){

    }

    ListNode(int data) {
        this.data = data;
        this.next = null;
    }

    ListNode(int data, ListNode next) {
        this.data = data;
        this.next = next;
    }
}

class ReorderList {
    public ListNode reorderList(ListNode head) {
        // 1. Find the middle node
        ListNode slow = head;
        ListNode fast = head;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode middleNode = slow;

        // 2. Reverse the second half portion
        ListNode prev = null;
        ListNode curr = middleNode.next;
        middleNode.next = null;

        while(curr != null){
            ListNode nxt = curr.next;
            curr.next = prev;

            prev = curr;
            curr = nxt;
        }

        // 3. Combine first & second half 
        ListNode fTail = head;
        ListNode sTail = prev;
        
        while(fTail != middleNode && sTail != null){
            // 4. Save the first and second next node
            ListNode fNxtNode = fTail.next;
            ListNode sNxtNode = sTail.next;

            // 5. Combine first and second half
            fTail.next = sTail;
            sTail.next = fNxtNode;
            
            // 6. Update pointers
            fTail = fNxtNode;
            sTail = sNxtNode;
        }

        return head;
    }
    
    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(3);
        ListNode node4 = new ListNode(4);
        ListNode node5 = new ListNode(5);

        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = node5;
        node5.next = null;

        ReorderList rl = new ReorderList();

        ListNode ans = rl.reorderList(head);
        ListNode curr = ans;

        while(curr != null){
            System.out.println(curr.data);
            curr = curr.next;
        }
        // Output: [1,5,2,4,3]
    }
}
