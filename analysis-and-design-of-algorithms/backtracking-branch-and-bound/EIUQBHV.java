
import java.util.Arrays;
import java.util.Scanner;

public class EIUQBHV {
    static Scanner scanner = new Scanner(System.in);
    static StringBuilder sb = new StringBuilder();

    public static void main(String[] args) {
        String input = scanner.next();
        char[] chars = input.toCharArray();
        Arrays.sort(chars);
        input = new String(chars);

        boolean[] used = new boolean[chars.length];
        
        backtrack("", input, used);

        System.out.println(count);
        System.out.print(sb.toString().trim());
    }

    static int count = 0;
    static void backtrack(String current, String input, boolean[] used) {
        if (current.length() == input.length()) {
            count++;
            sb.append(current).append("\n");
            return;
        }

        for (int i = 0; i < input.length(); i++) {
            if (used[i]) {
                continue;
            }

            if (i > 0 && input.charAt(i) == input.charAt(i - 1)
                    && !used[i - 1]) {
                continue;
            }

            used[i] = true;

            backtrack(current + input.charAt(i), input, used);

            used[i] = false;
        }
    }
}
