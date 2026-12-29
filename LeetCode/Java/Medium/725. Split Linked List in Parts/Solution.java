
class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {

        int length = 0;
        ListNode temp = head;

        // Step 1: Count nodes
        while (temp != null) {
            length++;
            temp = temp.next;
        }

        // Step 2: Calculate sizes
        int base = length / k;
        int extra = length % k;

        ListNode[] result = new ListNode[k];

        // Step 3: Split the list
        ListNode current = head;

        for (int i = 0; i < k; i++) {

            result[i] = current;

            int size = base;
            if (extra > 0) {
                size++;
                extra--;
            }

            // Move to the last node of this part
            for (int j = 1; j < size; j++) {
                current = current.next;
            }

            if (current != null) {
                ListNode nextPart = current.next;

                // Disconnect current part
                current.next = null;

                current = nextPart;
            }
        }

        return result;
    }
}