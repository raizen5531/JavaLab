import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (!stack.isEmpty() &&
                Math.abs(stack.peek() - ch) == 32) {

                stack.pop();

            } else {
                stack.push(ch);
            }
        }

        String result = "";

        for (char ch : stack) {
            result = result + ch;
        }

        System.out.println(result);
    }
}


