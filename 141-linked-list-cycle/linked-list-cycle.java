/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        Set<ListNode> s= new HashSet<>();
        ListNode t=head;
        if(head==null)
        return false;
        while(!s.contains(t))
        {
            s.add(t);
            t=t.next;
            if(t==null)
            return false;
        }
        return true;
    }
}