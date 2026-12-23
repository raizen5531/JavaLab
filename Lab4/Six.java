import java.util.*;

public class Six {

    public static String processString(String str) {
        char[] arr = new char[str.length()];
        int top = -1;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch == '#') {
                if (top >= 0) {
                    top--;
                }
            } else {
                top++;
                arr[top] = ch;
            }
        }

        return new String(arr, 0, top + 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String S = sc.nextLine();
        String T = sc.nextLine();

        String s1 = processString(S);
        String s2 = processString(T);

        System.out.println(s1.equals(s2));

        sc.close();
    }
}

