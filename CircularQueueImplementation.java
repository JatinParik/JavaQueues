class CircularQueue {
    private int[] arr;
    private int f = 0;  //front pointer
    private int r = 0;  //rear pointer
    private int size = 0;
    CircularQueue(int capacity) {
        arr = new int[capacity];
    }
    CircularQueue() {
        arr = new int[10];
    }
    void add(int val) throws Exception{
        if(size==arr.length) {
            throw new Exception("Queue is Full!");
        }
        if(r==arr.length) r = 0;
        arr[r++] = val;
        size++;
    }
    int remove() throws Exception{
        if(size==0) {
            throw new Exception("Queue is Empty!");
        }
        if(f==arr.length) f = 0;
        size--;
        return arr[f++];
    }
    int element() throws Exception {
        if(size==0) {
            throw new Exception("Queue is Empty!");
        }
        if(f==arr.length) f = 0;
        return arr[f];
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
        if(r>f) {
            for(int i = f; i<r; i++) {
                str += arr[i] + " ";
            }
            return str;
        } 
        for(int i = f; i<arr.length; i++) {
            str += arr[i] + " ";
        }
        for(int i = 0; i<r; i++) {
            str += arr[i] + " ";
        }
        return str;
    }
}

class CircularQueue2 {
    // private Node f;  --> no need of front pointer in case of circular queue
    private Node r;  // Rear pointer
    private int size = 0;
    void add(int val) {
        Node temp = new Node(val);
        if(size==0) {
            r = temp;
            r.next = r;
        }
        else {
            temp.next = r.next;
            r.next = temp;
            r = temp;
        }
        size++;
    }
    int remove() throws Exception {
        if(size==0) {
            throw new Exception("Queue is Empty!");
        }
        int x = r.next.val;
        r.next = r.next.next;
        size--;
        return x;
    }
    int element() throws Exception {
        if(size==0) {
            throw new Exception("Queue is Empty!");
        }
        return r.next.val;
    }
    int size() {
        return size;
    }
    boolean isEmpty() {
        return size==0;
    }
    public String toString() {
        if(size==0) return "";
        Node temp = r.next;
        String str = "";
        do {
            str += temp.val + " ";
            temp = temp.next;
        } while(temp != r.next);
        return str;
    }
}

public class CircularQueueImplementation {
    
    public static void main(String[] args) throws Exception {
        CircularQueue2 q = new CircularQueue2();
        System.out.println(q);
        System.out.println(q.isEmpty());
        for(int i = 1; i<=10; i++) {
            q.add(i);
        }
        System.out.println("Front Element : " + q.element());
        System.out.println("Size : " + q.size());
        System.out.println(q);
        for(int i = 1; i<=3; i++) {
            System.out.print(q.remove() + " ");
        }
        System.out.println();
        System.out.println("Front Element : " + q.element());
        System.out.println("Size : " + q.size());
        System.out.println(q);
        for(int i = 11; i<=12; i++) {
            q.add(i);
        }
        System.out.println(q);
        System.out.println("Front Element : " + q.element());
        System.out.println("Size : " + q.size());
        q.add(14);
        System.out.println(q);
        System.out.println("Front Element : " + q.element());
        System.out.println("Size : " + q.size());
        q.add(13);
        for(int i = 0; i<10; i++) {
            System.out.print(q.remove() + " ");
        }
        System.out.println();
        System.out.println("Front Element : " + q.element());
        System.out.println("Size : " + q.size());
        System.out.println(q);
        q.remove();
        System.out.println("Size : " + q.size());
        System.out.println(q);
        System.out.println("Front Element : " + q.element());
    }
}
