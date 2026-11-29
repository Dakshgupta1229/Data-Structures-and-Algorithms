class Node{
    int val;
    Node next;
    Node prev;
    Node(int val){
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}


class MyCircularDeque {
    Node head;
    Node tail;
    int size;
    int capacity;
    public MyCircularDeque(int k) {
        head = tail = null;
        size = 0;
        capacity = k;
    }
    
    public boolean insertFront(int value) {
        if(capacity==size) return false;
        Node temp = new Node(value);
        if(head==null){
            head = tail = temp;
        }
        else{
            head.prev = temp;
            temp.next = head;
            head = temp;
        }
        size++;
        return true;
    }
    
    public boolean insertLast(int value) {
        if(capacity==size) return false;
        Node temp = new Node(value);
        if(head==null){
            head = tail = temp;
        }
        else{
            tail.next = temp;
            temp.prev = tail;
            tail = temp;
        }
        size++;
        return true;
    }
    
    public boolean deleteFront() {
        if(head==null) return false;
        head = head.next;
        if(head!=null) head.prev = null;
        if(head==null) tail = null;
        size--;
        return true;
    }
    
    public boolean deleteLast() {
        if(head==null) return false;
        tail = tail.prev;
        if(tail!=null) tail.next = null;
        if(tail==null) head = null;
        size--;
        return true;
    }
    
    public int getFront() {
        if(head==null) return -1;
        return head.val;
    }
    
    public int getRear() {
        if(head==null) return -1;
        return tail.val;
    }
    
    public boolean isEmpty() {
        if(size==0) return true;
        return false;
    }
    
    public boolean isFull() {
        if(capacity==size) return true;
        return false;
    }
}

/**
 * Your MyCircularDeque object will be instantiated and called as such:
 * MyCircularDeque obj = new MyCircularDeque(k);
 * boolean param_1 = obj.insertFront(value);
 * boolean param_2 = obj.insertLast(value);
 * boolean param_3 = obj.deleteFront();
 * boolean param_4 = obj.deleteLast();
 * int param_5 = obj.getFront();
 * int param_6 = obj.getRear();
 * boolean param_7 = obj.isEmpty();
 * boolean param_8 = obj.isFull();
 */