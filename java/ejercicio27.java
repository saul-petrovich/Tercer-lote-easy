import java.util.ArrayList;

class Solution {
    public ListNode reverseList(ListNode head) {
        ArrayList<Integer> valores = new ArrayList<>();

        ListNode actual = head;
        while (actual != null) {
            valores.add(actual.val);
            actual = actual.next;
        }

        actual = head;
        int i = valores.size() - 1;
        while (actual != null) {
            actual.val = valores.get(i);
            i--;
            actual = actual.next;
        }

        return head;
    }
}
