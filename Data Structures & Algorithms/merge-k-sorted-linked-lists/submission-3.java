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
        if(lists.length == 0) {
            return null;
        }

        for(int i = 1; i < lists.length; i++) {
            lists[i] = mergeTwoLists(lists[i], lists[i - 1]);
        }
        return lists[lists.length - 1];
    }

    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
                if(l1 == null) {
            return l2;
        }

        if(l2 ==null) {
            return l1;
        }

        ListNode dum = new ListNode(0);
        ListNode n = dum;

        while(l1 != null & l2 != null) {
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
