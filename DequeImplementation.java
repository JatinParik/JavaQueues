class DQue {
    private NodeD front;
    private NodeD rear;
    private int size;
    void addFirst(int val) {
        NodeD temp = new NodeD(val);
        if(front == null) {
            front = rear = temp;
        } else {
            temp.next = front;
            front.prev = temp;
            front = temp;
        }
        size++;
    }
    void addLast(int val) {
        NodeD temp = new NodeD(val);
        if(rear==null) {
            front = rear = temp;
        } else {
            temp.prev = rear;
            rear.next = temp;
            rear = temp;
        }
        size++;
    }
    int removeFirst() throws Exception {
        if(size==0) {
            throw new Exception("Deque is Empty!");
        }
        int x = front.val;
        front = front.next;
        front.prev = null;
        size--;
        return x;
    }
    int removeLast() throws Exception {
        if(size==0) {
            throw new Exception("Deque is Empty!");
        }
        int x = rear.val;
        rear = rear.prev;
        rear.next = null;
        size--;
        return x;
    }
    int getFirst() throws Exception {
        if(size==0) {
            throw new Exception("Deque is Empty!");
        }
        return front.val;
    }

    int getLast() throws Exception {
        if(size==0) {
            throw new Exception("Deque is Empty!");
        }
        return rear.val;
    }
    int size() {
        return size;
    }
    boolean isEmpty() {
        return size==0;
    }
    public String toString() {
        if(size==0) return "[]";
        String str = "";
        NodeD temp = front;
        while(temp != null) {
            str += temp.val + " ";
            temp = temp.next;
        }
        return str;
    }
    void removeAll() {
        front = rear = null;
        size = 0;
    }
}

class NodeD {
    int val;
    NodeD next;
    NodeD prev;
    NodeD(int val) {
        this.val = val;
    }
}

class DQue2 {
    private int[] arr;
    private int front;
    private int rear = -1;
    private int size;
    DQue2(int capacity) {
        arr = new int[capacity];
        front = capacity;
    }
    DQue2() {
        arr = new int[10];
        front = 10;
    }
    void addFirst(int val) {
        if(size==arr.length) {
            System.out.println("Deque is Full!");
            return;
        }
        if(front==0) front = arr.length;
        arr[--front] = val;
        size++;
    }
    void addLast(int val) {
        if(size==arr.length) {
            System.out.println("Deque is Full!");
            return;
        }
        if(rear==arr.length-1) rear = -1;
        arr[++rear] = val;
        size++;
    }
    int removeFirst() {
        if(size==0) {
            System.out.println("Deque is Empty!"); 
            return -1;
        }
        if(front==arr.length) front = 0;
        size--;
        return arr[front++];
    }
    int removeLast() {
        if(size==0) {
            System.out.println("Deque is Empty!");
            return -1;
        }
        if(rear == -1) rear = arr.length-1;
        size--;
        return arr[rear--];
    }
    int getFirst() {
        if(size==0) {
            System.out.println("Deque is Empty!");
            return -1;
        }
        return arr[front];
    }
    int getLast() {
        if(size==0) {
            System.out.println("Deque is Empty!");
            return -1;
        }
        return arr[rear];
    }
    int size() {
        return size;
    }
    boolean isEmpty() {
        return size==0;
    }
    void removeAll() {
        front = arr.length;
        rear = -1;
        size = 0;
    }
    public String toString() {
        if(size==0) return "[]";
        String str = "";
        if(front<=rear) {
            for(int i = front; i<=rear; i++) {
                str += arr[i] + " ";
            }
            return str;
        } 
        for(int i = front; i<arr.length; i++) {
            str += arr[i] + " ";
        }
        for(int i = 0; i<=rear; i++) {
            str += arr[i] + " ";
        }
        return str;
    }
}
 
public class DequeImplementation {
   
    public static void main(String[] args) throws Exception{
        DQue2 dq = new DQue2(20);
        for(int i = 5; i>=1; i--) {
            dq.addFirst(i);
        }
        System.out.println(dq);
        System.out.println("Size : " + dq.size());
        for(int i = 6; i<=10; i++) {
            dq.addLast(i);
        }
        System.out.println(dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeFirst() + " ");
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeLast() + " ");
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getLast() + " ");
            dq.removeLast();
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getFirst() + " ");
            dq.removeFirst();
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        dq.removeAll();
        System.out.println(dq);
        System.out.println("Size : " + dq.size());
        for(int i = 5; i>=1; i--) {
            dq.addFirst(i);
        }
        System.out.println(dq);
        System.out.println("Size : " + dq.size());
        for(int i = 6; i<=10; i++) {
            dq.addLast(i);
        }
        System.out.println(dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeFirst() + " ");
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeLast() + " ");
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getLast() + " ");
            dq.removeLast();
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getFirst() + " ");
            dq.removeFirst();
        }
        System.out.println("\n" + dq);
        System.out.println("Size : " + dq.size());
    }
}
