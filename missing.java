import java.util.Scanner;

public class missing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enetr array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for(int i = 0; i< n; i++){
            arr[i] = sc.nextInt();
        }

         int sum = (n + 1) * (n + 2) / 2;
        int actualSum = 0;

        for (int i = 0; i < n; i++) {
            actualSum += arr[i];
        }

        int missing = sum - actualSum;

        System.out.println("Missing number: " + missing);
    }
}
