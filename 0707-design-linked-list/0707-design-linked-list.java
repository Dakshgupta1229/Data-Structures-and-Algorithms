class ListNode{
    int val;
    ListNode next;
    ListNode(int val){
        this.val = val;
        this.next = null;
    }
}

class MyLinkedList {
    ListNode head;
    ListNode tail;
    int size;
    public MyLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
    
    public int get(int index) {
        if(size==0 || index>=size) return -1;
        ListNode temp = head;
        int count = 0;
        while(temp!=null){
            if(index==count) return temp.val;
            temp = temp.next;
            count++;
        }
        return -1;
    }
    
    public void addAtHead(int val) {
        ListNode temp = new ListNode(val);
        if(head==null){
            head = temp;
            tail = temp;
            size++;
        }
        else{
            temp.next = head;
            head = temp;
            size++;
        }
    }
    
    public void addAtTail(int val) {
        ListNode temp = new ListNode(val);
        if(head==null){
            head = temp;
            tail = temp;
            size++;
        }
        else{
            tail.next = temp;
            tail = temp;
            size++;
        }
    }
    
    public void addAtIndex(int index, int val) {
        if(index>size) return;
        else if(index==0) addAtHead(val);
        else{
            ListNode temp = head;
            for(int i=0;i<index-1;i++){
                temp = temp.next;
            }
            ListNode t = new ListNode(val);
            t.next = temp.next;
            temp.next = t;
            if(t.next==null) tail = t;
            size++;
        }
    }
    
    public void deleteAtIndex(int index) {
        if(index>=size || size==0) return;
        else if(index==0){
            head = head.next;
            size--;
        }
        else{
            ListNode temp = head;
            for(int i=0;i<index-1;i++){
                temp = temp.next;
            }
            if(temp.next==tail) tail = temp;
            temp.next = temp.next.next;
            size--;
        }
        if(head==null){
            tail = null;
        }
    }
}

/**
 * Your MyLinkedList object will be instantiated and called as such:
 * MyLinkedList obj = new MyLinkedList();
 * int param_1 = obj.get(index);
 * obj.addAtHead(val);
 * obj.addAtTail(val);
 * obj.addAtIndex(index,val);
 * obj.deleteAtIndex(index);
 */