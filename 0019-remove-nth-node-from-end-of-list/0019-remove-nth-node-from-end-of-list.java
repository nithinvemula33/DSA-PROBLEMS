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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode t=head;
        
        int c=0;
        while(t!=null)
        {
            c++;
            t=t.next;
        }
        if(c==n)
        {
            head=head.next;
            return head;
        }

        int x=c-n-1;
        t=head;
        while(x>0)
        {
            x--;
            t=t.next;
        }
        t.next=t.next.next;
        return head;
    }
}