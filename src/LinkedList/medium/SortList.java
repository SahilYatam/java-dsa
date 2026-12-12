// 148. Sort List

package LinkedList.medium;

class ListNode {
    int val;
    ListNode next;

    ListNode() {}

    ListNode(int val) {
        this.val = val;
    }

    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}

public class SortList {
    public ListNode sortList(ListNode head) {
        if(head == null || head.next == null){
            return head;
        }

        // Split the list into two halves
        ListNode left = head;
        ListNode mid = getMid(head);

        // disconnect the two halves
        ListNode right = mid.next;
        mid.next = null;

        // Recursively sort the both halves
        left = sortList(left);
        right = sortList(right);
        
        // Merge both sorted havles
        return merge(left, right);
    }

    // Find the middle node using slow and fast pointers
    private ListNode getMid(ListNode head){
        
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
    
    // Merge two sorted linked lists
    private ListNode merge(ListNode list1, ListNode list2){

        // Dummy node simplifies the merging process
        ListNode dummy = new ListNode();
        ListNode tail = dummy;

        while(list1 != null && list2 != null){
            // Attach the smaller node to the merged list
            if(list1.val <= list2.val){
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }

            // Move the tail forward
            tail = tail.next;
        }

        // Attach any remaining nodes
        if(list1 != null){
            tail.next = list1;
        }

        if(list2 != null){
            tail.next = list2;
        }

        // Return the actual sorted list
        return dummy.next;
    }


    public static void main(String[] args) {
        
        // Create the linked list: 4 -> 2 -> 1 -> 3
        ListNode head = new ListNode(4);
        ListNode node2 = new ListNode(2);
        ListNode node3 = new ListNode(1);
        ListNode node4 = new ListNode(3);

        head.next = node2;
        node2.next = node3;
        node3.next = node4;
        node4.next = null;

        // Create Solution object and sort the list
        SortList sol = new SortList();
        ListNode result = sol.sortList(head);

        // Print the sorted linked list
        while (result != null) {
            System.out.println(result.val + " ");
            result = result.next;
        }

    }

}
