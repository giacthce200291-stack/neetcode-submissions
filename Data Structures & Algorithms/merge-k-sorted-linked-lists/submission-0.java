
class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<Integer> temp = new ArrayList<>();

        // Step 1: Collect all values
        for (ListNode l : lists) {
            while (l != null) {
                temp.add(l.val);
                l = l.next;
            }
        }

        // Step 2: Sort values
        Collections.sort(temp);

        // Step 3: Build a new linked list
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        for (int i : temp) {
            tail.next = new ListNode(i);
            tail = tail.next;
        }

        return dummy.next;
    }
}
