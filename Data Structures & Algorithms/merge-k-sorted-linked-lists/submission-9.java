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
        //if(lists == null || list.length == 0) {
        //    return null;
        //}

        return divide(lists, 0, lists.length -1);
    }


    private ListNode divide(ListNode[] lists, int l, int r) {
        if(l > r) {
            return null;
        }

        if(l == r) {
            return lists[l];
        }

        int mid = l + (r - l) / 2;
        ListNode left = divide(lists, l, mid);
        ListNode right = divide(lists, mid + 1, r);

        return conquer(left, right);
    }

    private ListNode conquer(ListNode l1, ListNode l2) {
        ListNode dum = new ListNode(0);
        ListNode n = dum;

        while(l1 != null && l2 != null) {
            if(l1.val < l2.val) {
                n.next = l1;
                l1 = l1.next;
            } else {
                n.next = l2;
                l2 = l2.next;
            }

            n = n.next;
        }

        if(l1 != null) {
            n.next = l1;
        } else {
            n.next = l2;
        }

    return dum.next;
    }
}
