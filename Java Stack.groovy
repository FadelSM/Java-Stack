import java.util.*;

class Solution {
    public static void main(String []argh) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNext()) {
            String input = sc.next();
            System.out.println(isBalanced(input));
        }

        sc.close();
    }

    public static boolean isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {
            if (c == '(' || c == '{' || c == '[') {
                stack.push(c); // push opening brackets
            } else if (c == ')' || c == '}' || c == ']') {
                if (stack.isEmpty()) return false; // nothing to match

                char top = stack.pop();
                if (!matches(top, c)) return false; // check if matching
            }
        }

        return stack.isEmpty(); // stack must be empty at the end
    }

    private static boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }
}
