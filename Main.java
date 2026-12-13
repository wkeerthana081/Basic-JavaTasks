
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter array size:");
        int n = sc.nextInt();

        int a[] = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.println("Enter target:");
        int target = sc.nextInt();

        int start = 0;
        int sum = 0;
        boolean found = false;

        for (int end = 0; end < n; end++) {
            sum = sum + a[end];

            while (sum > target && start <= end) {
                sum = sum - a[start];
                start++;
            }

            if (sum == target) {
                for (int i = start; i <= end; i++) {
                    System.out.print(a[i] + " ");
                }
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No subarray found");
        }
    }
}
