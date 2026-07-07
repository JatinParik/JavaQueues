import java.util.LinkedList;
import java.util.Queue;

public class FirstNegativeIntegerInEveryWindow {
    
    static int[] firstNegative(int[] arr, int k) {  //T.C --> O(n) and S.C --> O(1)
        int[] brr = new int[arr.length-k+1];
        int j = 0;
        for(int i = 0; i<=arr.length-k; i++) {
            if(j<i) j = i;
            while(j<i+k && arr[j]>=0) j++;
            if(j<i+k) brr[i] = arr[j];
            else brr[i] = 0;
        }
        return brr;
    }

    static int[] firstNegative2(int[] arr, int k) {  //T.C --> O(n2) and S.C --> O(1) 
        int[] brr = new int[arr.length-k+1];
        for(int i = 0; i<brr.length; i++) {
            int num = 0;
            for(int j = i; j<i+k; j++) {
                if(arr[j]<0) {
                    num = arr[j];
                    break;
                }
            }
            brr[i] = num;
        }
        return brr;
    }

    static int[] firstNegative3(int[] arr, int k) {  //T.C --> O(n) and S.C --> O(n)
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i<arr.length; i++) {
            if(arr[i]<0) q.add(i);
        }
        int[] brr = new int[arr.length-k+1];
        for(int i = 0; i<brr.length; i++) {
            if(q.size()>0 && q.element()<i) q.remove();
            if(q.size()==0 || q.element()>=i+k) brr[i] = 0;
            else brr[i] = arr[q.element()];
        }
        return brr;
    }
    public static void main(String[] args) {
        int[] arr = {-8, 2, 3, -6, 10};
        int k = 2;
        int[] result = firstNegative3(arr, k);
        for(int i : result) {
            System.out.print(i + " ");
        }
    }
}
