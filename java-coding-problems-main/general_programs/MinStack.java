package general_programs;

class MinStack {
    private class Node {
        int val;
        int min;
        Node next;
        public Node(int val) {
            this.val = val;
        }
    }
    private Node head;
    public MinStack() {
        this.head = null;
    }
    public void push(int val) {
        var node = new Node(val);
        if (this.head == null) {
            node.min = val;
        } else {
            node.min = Math.min(this.head.min, val);
        }
        node.next = this.head;
        this.head = node;
    }
    public void pop() {
        this.head = head.next;
    }
    public int top() {
        return this.head.val;
    }
    public int getMin() {
        return this.head.min;
    }

    public static void main(String[] args) {
        MinStack minStack = new MinStack();
        minStack.push(-2);
        minStack.push(0);
        minStack.push(-3);
        System.out.println("Min:"+minStack.getMin()); // return -3
        minStack.pop();
        System.out.println("Top:"+minStack.top());    // return 0
        System.out.println("Min:"+minStack.getMin()); // return -2
    }

}