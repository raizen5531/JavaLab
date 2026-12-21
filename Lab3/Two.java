import java.util.Stack;

public class Two {
    public static void main(String[] args) {

        String str = "Hello";
        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < str.length(); i++) {
            stack.push(str.charAt(i));
        }

        String reversed = "";

        while (!stack.isEmpty()) {
            reversed += stack.pop();
        }

        System.out.println("Original: " + str);
        System.out.println("Reversed: " + reversed);
    }
}
