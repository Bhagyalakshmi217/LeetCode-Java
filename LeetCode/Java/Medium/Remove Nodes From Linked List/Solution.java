class Solution {
    public ListNode removeNodes(ListNode head) {

        // Step 1: Reverse the linked list
        head = reverse(head);

        int max = head.val;
        ListNode temp = head;

        // Step 2: Remove smaller nodes
        while (temp != null && temp.next != null) {

            if (temp.next.val < max) {
                temp.next = temp.next.next;
            } 
            else {
                temp = temp.next;
                max = temp.val;
            }
        }

        // Step 3: Reverse again
        return reverse(head);
    }

    public ListNode reverse(ListNode head) {

        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }

        return prev;
    }
}