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
    public ListNode mergeKLists(ListNode[] lists) {


      if(lists == null || lists.length == 0)
            return null;
            
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a, b)-> a.val - b.val);

        for(ListNode i : lists){
            if(i != null)
            pq.offer(i);
        }

        ListNode res = new ListNode(0);
        ListNode curr = res;

        while(!pq.isEmpty()){
            ListNode tmp = pq.poll();
            curr.next = tmp;
            curr = curr.next;

            if(tmp.next != null) pq.offer(tmp.next);


        }

        return res.next;

    }
}
