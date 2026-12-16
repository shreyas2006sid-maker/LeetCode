class Solution {
    public ListNode[] splitListToParts(ListNode head, int k) {
        int n = 0;
        ListNode temp = head;
        while (temp != null) {
            n++;
            temp = temp.next;
        }

        int baseSize = n / k;
        int extra = n % k;

        ListNode[] parts = new ListNode[k];
        ListNode curr = head;

        for (int i = 0; i < k && curr != null; i++) {
            parts[i] = curr;
            int partSize = baseSize + (i < extra ? 1 : 0);

            for (int step = 1; step < partSize; step++) {
                curr = curr.next;
            }

            ListNode nextHead = curr.next;
            curr.next = null;
            curr = nextHead;
        }

        return parts;
    }
}