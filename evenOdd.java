import java.util.Scanner;
public class evenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int even = 0, odd = 0;
        n = Math.abs(n);
        while (n > 0) {
            int digit = n % 10;

            if (digit % 2 == 0) {
                even++;
            } else {
                odd++;
            }
            n = n / 10;
        }
        System.out.println("Even Digits = " + even);
        System.out.println("Odd Digits = " + odd);
    }
}
