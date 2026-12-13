package Phase1_LinearDataStructures;

public class ExpressionHandler {

    private int precedence(char operator) {
        if (operator == '*' || operator == '/') {
            return 2;
        }

        if (operator == '+' || operator == '-') {
            return 1;
        }

        return 0;
    }

    public String infixToPostfix(String expression) {

        StackUsingLinkedList operators =
                new StackUsingLinkedList();

        String result = "";

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == ' ') {
                continue;
            }

            if (Character.isLetterOrDigit(ch)) {
                result = result + ch;
            } else {
                while (true) {
                    String top = operators.pop();

                    if (top == null) {
                        break;
                    }

                    char topOperator = top.charAt(0);

                    if (precedence(topOperator) >= precedence(ch)) {
                        result = result + topOperator;
                    } else {
                        operators.push(top);
                        break;
                    }
                }

                operators.push(String.valueOf(ch));
            }
        }

        String operator;

        while ((operator = operators.pop()) != null) {
            result = result + operator;
        }

        return result;
    }
}
