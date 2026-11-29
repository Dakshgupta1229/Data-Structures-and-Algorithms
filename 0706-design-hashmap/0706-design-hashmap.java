class Node{
    int key;
    int value;
    Node next;
    Node(int key,int value){
        this.key = key;
        this.value = value;
        next = null;
    }
}

class MyHashMap {
    Node head;
    int size;
    public MyHashMap() {
        head = null;
        size=0;
    }
    
    public void put(int key, int value) {
        if(head==null){
            Node t = new Node(key,value);
            head = t;
            size++;
        }
        else{
            boolean flag = false;
            Node temp = head;
            while(temp!=null){
                if(temp.key==key){
                    temp.value = value;
                    flag = true;
                    break;
                }
                temp = temp.next;
            }
            if(flag==false){
                Node t = new Node(key,value);
                t.next = head;
                head = t;
                size++;
            }
        }
    }
    
    public int get(int key) {
        Node temp = head;
        while(temp!=null){
            if(temp.key==key){
                return temp.value;
            }
            temp = temp.next;
        }
        return -1;
    }
    
    public void remove(int key) {
        if(head==null) return;
        if(head.key==key){
            head = head.next;
            return;
        }
        if(head.next==null) return;
        else{
            Node temp = head;
            while(temp!=null && temp.next!=null && temp.next.key!=key){
                temp = temp.next;
            }
            if(temp!=null && temp.next!=null && temp.next.key==key){
                temp.next = temp.next.next;
                return;
            }
        }
    }
}

/**
 * Your MyHashMap object will be instantiated and called as such:
 * MyHashMap obj = new MyHashMap();
 * obj.put(key,value);
 * int param_2 = obj.get(key);
 * obj.remove(key);
 */