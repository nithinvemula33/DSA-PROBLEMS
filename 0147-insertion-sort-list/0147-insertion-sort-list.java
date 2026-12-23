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
    public ListNode insertionSortList(ListNode head) {
        List<Integer>al=new ArrayList<>();
        ListNode t=head;
        while(t!=null)
        {
            al.add(t.val);
            t=t.next;
        }
        Collections.sort(al);
        t=head;
        int i=0;
        while(t!=null)
        {
            t.val=al.get(i++);
            t=t.next;
        }
        return head;
    }
}