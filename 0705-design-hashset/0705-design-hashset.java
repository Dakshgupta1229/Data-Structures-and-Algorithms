class Node{
    int val;
    Node next;
    Node(int val){
        this.val = val;
        this.next = null;
    }
}

class MyHashSet {
    Node head;
    public MyHashSet() {
        head = null;
    }
    
    public void add(int key) {
        if(contains(key)) return;
        Node temp = new Node(key);
        if(head==null){
            head = temp;
        }
        else{
            temp.next = head;
            head = temp;
        }
    }
    
    public void remove(int key) {
        if(head!=null && head.val==key) head = head.next;
        Node temp = head;
        while(temp!=null && temp.next!=null){
            if(temp.next.val==key){
                temp.next = temp.next.next;
                break;
            }
            temp = temp.next;
        }
    }
    
    public boolean contains(int key) {
        Node temp = head;
        while(temp!=null){
            if(temp.val==key) return true;
            temp = temp.next;
        }
        return false;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */