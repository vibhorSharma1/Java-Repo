import java.util.Stack;

class MyStack {
    Stack<Character> stack = new Stack<>();

    boolean matches(char open, char close) {
        return (open == '(' && close == ')') ||
               (open == '{' && close == '}') ||
               (open == '[' && close == ']');
    }

    boolean isValid(String str) {
        for (int i = 0; i < str.length(); i++) {
            char current = str.charAt(i);
            if (current == '(' || current == '{' || current == '[') {
                stack.push(current);
            } else if (current == ')' || current == '}' || current == ']') {
                if (stack.isEmpty() || !matches(stack.pop(), current)) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }
}

public class ValidParentheses {
    public static void main(String[] args) {
        String str = "{({[}]})}";
        MyStack s = new MyStack();
        if (s.isValid(str)) {
            System.out.println("It is valid");
        } else {
            System.out.println("Invalid");
        }
    }
}
