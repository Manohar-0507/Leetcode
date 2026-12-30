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
    private ListNode f;

    public boolean isPalindrome(ListNode head) {
        f=head;
        return check(head);
    }
    private boolean check(ListNode cur){
        if (cur==null){
            return true;
        }
        if(!check(cur.next)){
            return false;
        }
        boolean match=(cur.val==f.val);
        f=f.next;
        return match;
    }
}