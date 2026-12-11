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
    public ListNode deleteMiddle(ListNode head) {
        ListNode t=head;
        int c=0;
        if(head.next==null)
        {
            head=head.next;
            return head;
        }
        while(t!=null)
        {
            c++;
            t=t.next;
        }
        int n=(c/2)-1;
        t=head;
        while(n>0)
        {
            n--;
            t=t.next;
        }
        t.next=t.next.next;
        return head;

    }
}