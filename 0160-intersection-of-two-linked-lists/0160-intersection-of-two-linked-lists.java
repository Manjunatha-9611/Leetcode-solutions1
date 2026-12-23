/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        List<ListNode> a = new ArrayList<>();
        List<ListNode> b = new ArrayList<>();

        ListNode curr = headA;
        while(curr!= null){
            a.add(curr);
            curr = curr.next;
        }
        curr = headB;
        while(curr!= null){
            b.add(curr);
            curr = curr.next;
        }
        System.out.println(a);
        System.out.println(b);
        //
        ListNode joining = null;
        int i = a.size() - 1;
        int j = b.size() - 1;
        while(i >= 0 && j >=0 && a.get(i) == b.get(j)){
            joining = a.get(i);
            i--;
            j--;
        }
        return joining;
    }
}