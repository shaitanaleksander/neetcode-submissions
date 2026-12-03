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
    public ListNode deleteNodes(ListNode head, int m, int n) {

        ListNode start = head;

        int count = m;

        while(start != null){
            
            count--;

            if(count == 0){
                int r = n;

                while(start.next != null && r != 0){
                    start.next = start.next.next;
                    r--;
                }
            
                count = m;
            }

            start = start.next;
        }
        return head;
    }
}
