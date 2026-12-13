
import java.util.*;

public class longest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a string:");
        String s = sc.nextLine();

        int start = 0;
        int max = 0;

        HashSet<Character> set = new HashSet<>();

        for (int end = 0; end < s.length(); end++) {

            while (set.contains(s.charAt(end))) {
                set.remove(s.charAt(start));
                start++;
            }

            set.add(s.charAt(end));

            int length = end - start + 1;

            if (length > max) {
                max = length;
            }
        }

        System.out.println(max);
    }
}
