/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeKLists(ListNode[] lists) {
        List<Integer> nodes = new ArrayList<>();
        for(ListNode l : lists) {
            while(l != null) {
                nodes.add(l.val);
                l = l.next;
            }
        }

        Collections.sort(nodes);

        ListNode res = new ListNode(0);
        ListNode cur = res;
        for(int n : nodes) {
            cur.next = new ListNode(n);
            cur = cur.next;
        }

        return res.next;
    }
}
