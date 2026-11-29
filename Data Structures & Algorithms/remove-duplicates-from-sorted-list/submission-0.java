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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null) return head;

        Set<Integer> set = new HashSet<>();
        ListNode result = head;
        set.add(head.val);

        while(head.next != null){

            if(set.contains(head.next.val)) head.next = head.next.next;
            else {
                set.add(head.next.val);
                head = head.next;
                }
        }

        return result;
    }
}
