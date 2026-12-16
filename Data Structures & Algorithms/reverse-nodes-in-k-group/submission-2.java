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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dum = new ListNode(0, head);
        ListNode gpPrv = dum;

        while(true) {
            ListNode kth = getKth(gpPrv, k);
            if(kth == null) {
                break;
            }

            ListNode groupNext = kth.next;

            ListNode prev = kth.next;
            ListNode curr = gpPrv.next;

            while(curr != groupNext) {
                ListNode temp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = temp;
            }

            ListNode tmp = gpPrv.next;
            gpPrv.next = kth;
            gpPrv = tmp;

            
        }
        return dum.next;
    }

    private ListNode getKth(ListNode curr, int k) {
        while(curr != null && k > 0) {
            curr = curr.next;
            k--;

        }
        return curr;
    }
}
