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
       Stack<ListNode>s1=new Stack<>();
        Stack<ListNode>s2=new Stack<>();
        while(headA!=null){
            s1.push(headA);
            headA=headA.next;
        }
        while(headB!=null){
            s2.push(headB);
            headB=headB.next;
        }
        ListNode i=null;
        while(!s1.isEmpty()&&!s2.isEmpty()){
            if(s1.peek()==s2.peek()){
                i=s1.pop();
                s2.pop();
            }
            else break;
        }return i;
    }
}