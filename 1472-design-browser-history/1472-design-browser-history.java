class Node{
    String str;
    Node next;
    Node prev;
    Node(String str){
        this.str = str;
        this.next = null;
        this.prev = null;
    }
}

class BrowserHistory {
    Node head;
    Node tail;
    int size;
    int current;
    public BrowserHistory(String homepage) {
        Node t = new Node(homepage);
        head=tail=t;
        size++;
        current = 1;
    }
    
    public void visit(String url) {
        size = current;
        Node t = new Node(url);
        if(head==null){
            head=tail=t;
        }
        else{
            tail.next = t;
            t.prev = tail;
            tail = t;
        }
        size++;
        current++;
    }
    
    public String back(int steps) {
        if(current-steps>0){
            while(steps>0){
                tail = tail.prev;
                steps--;
                current--;
            }
            return tail.str;
        }
        while(current>1){
            tail = tail.prev;
            current--;
        }
        return tail.str;
    }
    
    public String forward(int steps) {
        if(steps+current<=size){
            while(steps>0){
                tail = tail.next;
                steps--;
                current++;
            }
            return tail.str;
        }
        int rem = size - current;
        while(rem>0){
            rem--;
            tail = tail.next;
            current++;
        }
        return tail.str;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */