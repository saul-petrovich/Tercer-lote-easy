class Solution {
    public ListNode removeElements(ListNode head, int val) {
        while (head != null && head.val == val) {
            head = head.next;
        }

        ListNode actual = head;

        while (actual != null && actual.next != null) {
            if (actual.next.val == val) {
                actual.next = actual.next.next;
            } else {
                actual = actual.next;
            }
        }

        return head;
    }
}
