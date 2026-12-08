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
    public ListNode reverseList(ListNode head) {
        if(head==null){
            return head;
        }
        ListNode temp=head;
        ListNode temp2=temp.next;
        ListNode newHead=null;
        while(temp!=null){
            temp2=temp.next;
            temp.next=newHead;
            newHead=  temp;
            temp=temp2;
        }
        return newHead;
    }
}