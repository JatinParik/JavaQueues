import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class InterleaveTheFirstHalfWithSecondHalf {
    
    static void rearrangeQueue(Queue<Integer> q) {
        Queue<Integer> temp = new LinkedList<>();
        int n = q.size()/2;
        for(int i = 1; i<=n; i++) {  //can't put q.size() in for loop as q.size() changes after each iteration
            temp.add(q.remove());
        }
        while(temp.size()>0) {
            q.add(temp.remove());
            q.add(q.remove());
        }
    }

    static void rearrangeQueue2(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        Stack<Integer> gt = new Stack<>();
        int n = q.size();
        for(int i = 1; i<=n/2; i++) {
            st.push(q.remove());
        }
        while(q.size()>0) gt.push(q.remove());
        while(st.size()>0) {
            q.add(gt.pop());
            q.add(st.pop());
        }
        while(q.size()>0) st.push(q.remove());
        while(st.size()>0) q.add(st.pop());
    }

    static void rearrangeQueue3(Queue<Integer> q) {
        Stack<Integer> st = new Stack<>();
        int n = q.size();
        for(int i = 1; i<=n/2; i++) {
            st.push(q.remove());
        }
        while(st.size()>0) q.add(st.pop());
        for(int i = 1; i<=n/2; i++) {
            st.push(q.remove());
        }
        while(st.size()>0) {
            q.add(st.pop());
            q.add(q.remove());
        }
        while(q.size()>0) st.push(q.remove());
        while(st.size()>0) q.add(st.pop());
    }
    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        for(int i = 1; i<=8; i++) q.add(i);
        System.out.println(q);
        rearrangeQueue(q);
        System.out.println(q);
    }
}
