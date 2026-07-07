import java.util.*;

class MyStack {  //Push efficient --> means push() takes O(1) T.C but pop() and peek() takes O(n) T.C
    Queue<Integer> q = new LinkedList<>();

    void push(int val) {  //T.C and S.C --> O(1)
        q.add(val);
    }
    int pop() {  //T.C --> O(n), S.C --> O(1)
        for(int i = 1; i<=q.size()-1; i++) {
            q.add(q.remove());
        }
        return q.remove();
    }
    int peek() {  //T.C --> O(n), S.C --> O(1)
        for(int i = 1; i<=q.size()-1; i++) {
            q.add(q.remove());
        }
        int x = q.remove();
        q.add(x);
        return x;
    }
    int size() {  //T.C and S.C --> O(1)
        return q.size();
    }
    boolean isEmpty() {  //T.C and S.C --> O(1)
        return q.size()==0;
    }
}

class MyStack2 {  //Pop and Peek efficient
    Queue<Integer> q = new LinkedList<>();

    void push(int val) {  //T.C --> O(n), S.C --> O(1)
        q.add(val);
        if(q.size()>1) {
            for(int i = 1; i<=q.size()-1; i++) {
                q.add(q.remove());
            }
        }
    }
    int pop() {  //T.C and S.C --> O(1)
        return q.remove();
    }
    int peek() {  //T.C and S.C --> O(1)
        return q.element();
    }
    int size() {  //T.C and S.C --> O(1)
        return q.size();
    }
    boolean isEmpty() {  //T.C and S.C --> O(1)
        return q.size()==0;
    }
}

public class ImplementingStackUsingQueue {
    
    public static void main(String[] args) {
        
    }
}
