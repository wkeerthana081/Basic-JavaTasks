
import java.util.Scanner;
import java.util.HashSet;

public class insertion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int arr1[] = new int[n];

        for (int i = 0; i < n; i++) {
            arr1[i] = sc.nextInt();
        }

        int m = sc.nextInt();
        int arr2[] = new int[m];

        for (int i = 0; i < m; i++) {
            arr2[i] = sc.nextInt();
        }

        HashSet<Integer> set = new HashSet<>();

        for (int i = 0; i < n; i++) {
            set.add(arr1[i]);
        }

        HashSet<Integer> result = new HashSet<>();

        for (int i = 0; i < m; i++) {
            if (set.contains(arr2[i])) {
                result.add(arr2[i]);
            }
        }

        System.out.println(result);
    }
}