class Queues {
    private int frontPointer = 0;  //place where current peek element is present
    private int rearPointer = 0;  //place where upcoming new element will be placed
    private int[] arr;
    Queues(int initialCapacity) {
        arr = new int[initialCapacity];
    }
    Queues() {
        arr = new int[50];
    }
    void add(int val) {
        if(rearPointer == arr.length) {
            int[] brr = new int[arr.length*2];
            for(int i = 0; i<arr.length; i++) {
                brr[i] = arr[i];
            }
            arr = brr;
        }
        arr[rearPointer++] = val;
    }
    int remove() {
        if(frontPointer==rearPointer) {
            System.out.println("No Elements to Remove");
            return -1;
        }
        return arr[frontPointer++];
    }
    int poll() {
        if(frontPointer==rearPointer) {
            System.out.println("No Elements to Remove");
            return -1;
        }
        return arr[frontPointer++];
    }
    int element() {
        if(frontPointer==rearPointer) {
            System.out.println("Empty Queue");
            return -1;
        }
        return arr[frontPointer];
    }
    int peek() {
        if(frontPointer==rearPointer) {
            System.out.println("Empty Queue");
            return -1;
        }
        return arr[frontPointer];
    }
    int size() {
        return rearPointer-frontPointer;
    }
    boolean isEmpty() {
        return rearPointer-frontPointer==0;
    }
    public String toString() {
        String str = "";
        for(int i = frontPointer; i<rearPointer; i++) {
            str += arr[i] + " ";
        }
        return str;
    }
}

class Queues2 {
    private Node frontPointer;
    private Node rearPointer;
    private int size = 0;
    void add(int val) {
        Node temp = new Node(val);
        if(frontPointer==null) {
            frontPointer = rearPointer = temp;
        } else {
            rearPointer.next = temp;
            rearPointer = temp;
        }
        size++;
    }
    int remove() {
        if(frontPointer==null) {
            System.out.println("Queue is Empty");
            return -1;
        }
        int x = frontPointer.val;
        frontPointer = frontPointer.next;
        size--;
        return x;
    }
    int peek() {
        if(frontPointer==null) {
            System.out.println("Queue is Empty");
            return -1;
        }
        return frontPointer.val;
    }
    int size() {
        return size;
    }
    boolean isEmpty() {
        return size==0;
    }
    public String toString() {
        String str = "";
        Node temp = frontPointer;
        while(temp != null) {
            str += temp.val + " ";
            temp = temp.next;
        }
        return str;
    }
}

class Node {
    int val;
    Node next;
    Node(int val) {
        this.val = val;
    }
}

public class QueueImplementation {

    public static void main(String[] args) {
        Queues q = new Queues(10);
        for(int i = 1; i<=10; i++) {
            q.add(i);
        }
        System.out.println(q);
        while(q.size()>0) {
            System.out.print(q.peek() + " ");
            q.remove();
        }
        System.out.println();
        for(int i = 11; i<=20; i++) {
            q.add(i);
        }
        System.out.println(q);
        while(q.size()>0) {
            System.out.print(q.element() + " "); 
            q.poll();
        }
        System.out.println();
        System.out.println(q.remove());
        System.out.println(q.isEmpty());


        Queues2 q2 = new Queues2();
        for(int i = 1; i<=10; i++) {
            q2.add(i);
        }
        System.out.println(q2);
        while(q2.size()>0) {
            System.out.print(q2.peek() + " ");
            q2.remove();
        }
        System.out.println();
        System.out.println(q2.remove());
        System.out.println(q2.isEmpty());
    }
}