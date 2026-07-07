import java.util.*;
    
public class BasicOfQueues {
    
    static void printQueue(Queue<Integer> q1) {
        Queue<Integer> q2 = new LinkedList<>();
        while(q1.size()>0) {
            System.out.print(q1.element() + " ");
            q2.add(q1.remove());
        }
        while(q2.size()>0) q1.add(q2.remove());
        System.out.println();
    }

    static void printQueue2(Queue<Integer> q) {
        int[] arr = new int[q.size()];
        for(int i = 0; i<arr.length; i++) {
            System.out.print(q.element() + " ");
            arr[i] = q.remove();
        }
        for(int i : arr) {
            q.add(i);
        }
        System.out.println();
    }

    static void reverseCall(Queue<Integer> q) {
        if(q.isEmpty()) return;
        int num = q.remove();
        reverseCall(q);
        System.out.print(num + " ");
        q.add(num);
    }

    static void printReverse(Queue<Integer> q) {
        reverseCall(q);
        Stack<Integer> st = new Stack<>();
        while(q.size()>0) st.push(q.remove());
        while(st.size()>0) q.add(st.pop());
        System.out.println();
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>(); 
        for(int i = 1; i<=10; i++) {
            q.add(i);
        }
        printQueue(q);
        printReverse(q);
        printQueue2(q);
        System.out.println(q);
    }
}