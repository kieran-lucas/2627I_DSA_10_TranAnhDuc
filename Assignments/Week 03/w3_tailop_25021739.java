import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringJoiner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class w3_tailop_25021739 {
    private static final Pattern TOKENS = Pattern.compile(
            "(?:\\d+(?:\\.\\d*)?|\\.\\d+)(?:[eE][+-]?\\d+)?|[\\p{L}_][\\p{L}\\p{N}_]*|\\S");

    static int priority(char op) {
        if (op == '+' || op == '-') {
            return 1;
        }
        if (op == '*' || op == '/') {
            return 2;
        }
        return op == '^' ? 4 : 0;
    }

    private static int precedence(String op) {
        return op.startsWith("u") ? 3 : priority(op.charAt(0));
    }

    static String convert(String infix) {
        return infixToPostfix(infix);
    }

    public static String infixToPostfix(String infix) {
        Deque<String> operators = new ArrayDeque<>();
        StringJoiner postfix = new StringJoiner(" ");
        Matcher tokens = TOKENS.matcher(infix);
        boolean needsOperand = true;
        while (tokens.find()) {
            String token = tokens.group();
            char symbol = token.charAt(0);
            if (token.equals("(")) {
                require(needsOperand);
                operators.push(token);
            } else if (token.equals(")")) {
                require(!needsOperand);
                while (!operators.isEmpty() && !operators.peek().equals("(")) {
                    postfix.add(operators.pop());
                }
                require(!operators.isEmpty());
                operators.pop();
            } else if (token.length() == 1 && priority(symbol) > 0) {
                if (needsOperand) {
                    require(symbol == '+' || symbol == '-');
                    operators.push("u" + symbol);
                } else {
                    while (!operators.isEmpty() && !operators.peek().equals("(")) {
                        int top = precedence(operators.peek());
                        if (top < priority(symbol) || top == priority(symbol) && symbol == '^') {
                            break;
                        }
                        postfix.add(operators.pop());
                    }
                    operators.push(token);
                    needsOperand = true;
                }
            } else {
                require(needsOperand && (Character.isLetterOrDigit(symbol) || symbol == '_'
                        || symbol == '.' && token.length() > 1));
                postfix.add(token);
                needsOperand = false;
            }
        }
        require(!needsOperand);
        while (!operators.isEmpty()) {
            require(!operators.peek().equals("("));
            postfix.add(operators.pop());
        }
        return postfix.toString();
    }

    private static void require(boolean valid) {
        if (!valid) {
            throw new IllegalArgumentException("Malformed infix expression");
        }
    }

    public static void main(String[] args) {
        String expression = args.length == 0 ? "A + B * C - D / E" : String.join(" ", args);
        System.out.println("Infix: " + expression);
        System.out.println("Postfix: " + convert(expression));
    }
}
