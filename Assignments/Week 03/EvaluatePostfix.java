import edu.princeton.cs.algs4.StdIn;
import edu.princeton.cs.algs4.StdOut;
import java.util.ArrayDeque;
import java.util.Deque;

public class EvaluatePostfix {
    public static double evaluate(String expression) {
        Deque<Double> values = new ArrayDeque<>();
        for (String token : expression.trim().split("\\s+")) {
            if (token.equals("u+") || token.equals("u-")) {
                double value = pop(values);
                values.push(token.equals("u-") ? -value : value);
            } else if (token.length() == 1 && "+-*/^".indexOf(token.charAt(0)) >= 0) {
                double right = pop(values);
                double left = pop(values);
                switch (token.charAt(0)) {
                    case '+': values.push(left + right); break;
                    case '-': values.push(left - right); break;
                    case '*': values.push(left * right); break;
                    case '/': values.push(left / right); break;
                    default: values.push(Math.pow(left, right));
                }
            } else {
                values.push(Double.parseDouble(token));
            }
        }
        if (values.size() != 1) {
            throw new IllegalArgumentException("Malformed postfix expression");
        }
        return values.pop();
    }

    private static double pop(Deque<Double> values) {
        if (values.isEmpty()) {
            throw new IllegalArgumentException("Missing operand");
        }
        return values.pop();
    }

    public static void main(String[] args) {
        StdOut.println(evaluate(StdIn.readAll()));
    }
}
