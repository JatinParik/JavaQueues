import java.util.Stack;

class QueueS {  //Add efficient
    Stack<Integer> st = new Stack<>();

    void add(int val) {  //O(1)
        st.push(val);
    }
    int remove() {  //O(n)
        Stack<Integer> temp = new Stack<>();
        while(st.size()>1) temp.push(st.pop());
        int x = st.pop();
        while(temp.size()>0) st.push(temp.pop());
        return x;
    }
    int element() {  //O(n)
        Stack<Integer> temp = new Stack<>();
        while(st.size()>1) temp.push(st.pop());
        int x = st.peek();
        while(temp.size()>0) st.push(temp.pop());
        return x;
    }
    int size() {
        return st.size();
    }
    boolean isEmpty() {
        return st.size()==0;
    }
}

class QueueS2 {  //Remove and Element efficient
    Stack<Integer> st = new Stack<>();

    void add(int val) {  //O(n)
        Stack<Integer> temp = new Stack<>();
        while(st.size()>0) temp.push(st.pop());
        st.push(val);
        while(temp.size()>0) st.push(temp.pop());
    }
    int remove() {  //O(1)
        return st.pop();
    }
    int element() {  //O(1)
        return st.peek();
    }
    int size() {
        return st.size();
    }
    boolean isEmpty() {
        return st.size()==0;
    }
}

public class ImplementingQueueUsingStacks {
    
    public static void main(String[] args) {
        
    }
}
