import java.util.*;

public class ReverseK_ElementsOfA_Queue {
    
    static void reverseK(Queue<Integer> q, int k) {
        Queue<Integer> q2 = new LinkedList<>();
        Stack<Integer> st = new Stack<>();
        for(int i = 0; i<k; i++) {
            st.push(q.remove());
        }
        while(q.size()>0) q2.add(q.remove());
        while(st.size()>0) q.add(st.pop());
        while(q2.size()>0) q.add(q2.remove());
    }

    static void reverseK2(Queue<Integer> q, int k) {  //better approach
        Stack<Integer> st = new Stack<>();
        for(int i = 1; i<=k; i++) {
            st.push(q.remove());
        }
        while(st.size()>0) q.add(st.pop());
        for(int i = k+1; i<=q.size(); i++) {
            q.add(q.remove());
        }
    }

    public static void main(String[] args) {
        Queue<Integer> q = new LinkedList<>();
        int k = 6;
        for(int i = 1; i<=10; i++) {
            q.add(i);
        }
        System.out.println(q);
        reverseK2(q, k);
        System.out.println(q);
    }
}
