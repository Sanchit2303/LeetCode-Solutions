class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if(head == null || head.next == null || k == 1){
            return head;
        }

        ListNode temp = head;
        int size = 0;

        while(temp != null){
            size++;
            temp = temp.next;
        }

        if(size < k){
            return head;
        }

        temp = head;

        for(int i = 1; i < k; i++){
            temp = temp.next;
        }

        ListNode store = temp.next;

        // First k nodes disconnect
        temp.next = null;

        // Reverse first k nodes
        ListNode newhead = recrev(head);

        // Original head is now last node
        head.next = reverseKGroup(store, k);

        return newhead;
    }

    public ListNode recrev(ListNode head){

        if(head == null || head.next == null){
            return head;
        }

        ListNode newhead = recrev(head.next);

        head.next.next = head;
        head.next = null;

        return newhead;
    }
}