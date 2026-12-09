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
    public ListNode reverse (ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        ListNode front = null;

        while (curr != null){
            front = curr.next;
            curr.next = prev;
            prev = curr;
            curr = front;
        }
        return prev;
    }
    public boolean isPalindrome(ListNode head) {
        if (head == null)return true;


        ListNode slow = head;
        ListNode fast = head;


        while (fast.next != null && fast.next.next!= null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode secondhalf = reverse(slow.next);
        ListNode p1 = head;
        ListNode p2 = secondhalf;

        boolean ispalin = true;

        while (p2!= null){
            if (p1.val != p2.val){
                ispalin = false;
                break;
            }
            p1 = p1.next;
            p2 = p2.next;
        }
        return ispalin;
    }
}