import java.util.*;

public class BasicsOfDeque {
    
    public static void main(String[] args) {
        Deque<Integer> dq = new LinkedList<>();
        for(int i = 5; i>=1; i--) {
            dq.addFirst(i);
        }
        System.out.println(dq);
        for(int i = 6; i<=10; i++) {
            dq.addLast(i);
        }
        System.out.println(dq);
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeFirst() + " ");
        }
        System.out.println("\n" + dq);
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.removeLast() + " ");
        }
        System.out.println("\n" + dq);
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getLast() + " ");
            dq.removeLast();
        }
        System.out.println("\n" + dq);
        for(int i = 1; i<=2; i++) {
            System.out.print(dq.getFirst() + " ");
            dq.removeFirst();
        }
        System.out.println("\n" + dq);
        System.out.println(dq.removeAll(dq));  //removes all elements of Deque
        System.out.println(dq);
    }
}
