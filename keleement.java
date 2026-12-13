
import java.util.Scanner;
import java.util.PriorityQueue;
import java.util.HashSet;

public class keleement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int k = sc.nextInt();

        HashSet<Integer> set = new HashSet<>();
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        for (int i = 0; i < n; i++) {
            if (set.add(arr[i])) {
                pq.add(arr[i]);

                if (pq.size() > k) {
                    pq.poll();
                }
            }
        }

        if (pq.size() < k) {
            System.out.println("Kth Largest Element Not Found");
        } else {
            System.out.println(pq.peek());
        }
    }
}