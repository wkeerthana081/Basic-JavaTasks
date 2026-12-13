import java.util.Scanner;
import java.util.Arrays;
public class sort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        int freq[] = new int[256];
        for (int i = 0; i < str.length(); i++) {
            freq[str.charAt(i)]++;
        }
        Character arr[] = new Character[256];

        for (int i = 0; i < 256; i++) {
            arr[i] = (char)i;
        }

        Arrays.sort(arr, (a, b) -> {
            if (freq[a] != freq[b]) {
                return freq[b] - freq[a];
            }
            return a - b;
        });

        for (int i = 0; i < 256; i++) {
            if (freq[arr[i]] > 0) {
                for (int j = 0; j < freq[arr[i]]; j++) {
                    System.out.print(arr[i]);
                }
            }
        }
    }
}