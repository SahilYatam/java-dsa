// 25. Reverse Nodes in k-Group

package LinkedList.Hard;


class ListNode {
    int val;
    ListNode next;

    ListNode() {
    }

    public ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

class ReverseKGroup {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        
        ListNode groupPrev = dummy;
        ListNode groupStart = head;
        ListNode kth = groupStart;
        int count = 1;

        while(groupStart != null){
            kth = groupStart;
            count = 1;

            while(kth != null && count < k){
                kth = kth.next;
                count++;
            }

            if(kth == null){
                break;
            }

            ListNode groupNxt = kth.next;
            ListNode prev = groupNxt;
            ListNode curr = groupStart;

            while(curr != groupNxt){
                ListNode nxt = curr.next;

                curr.next = prev;
                prev = curr;
                curr = nxt;
            }

            groupPrev.next = prev;
            groupPrev = groupStart;
            groupStart = groupNxt;
        }
        return dummy.next;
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

        int k = 2;

        ReverseKGroup rkg = new ReverseKGroup();
        ListNode result = rkg.reverseKGroup(head, k);

        while(result != null){
            System.out.println(result.val + " ");

            result = result.next;
        }

        // Expected Output: [2,1,4,3,5]
    }
}
