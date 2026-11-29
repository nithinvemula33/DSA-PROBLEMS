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
    public boolean isPalindrome(ListNode head) {
        ListNode t=head;
        List<Integer> lt=new ArrayList<>();
        while(t!=null)
        {
            lt.add(t.val);
            t=t.next;
        }
        t=head;
        int i=lt.size()-1;
        while(t!=null)
        {
            if(t.val!=lt.get(i))return false;
            t=t.next;
            i--;
        }
        return true;
    }
}