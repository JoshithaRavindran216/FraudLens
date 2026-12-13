package Phase1_LinearDataStructures;
public class ExpressionTest {

    public static void main(String[] args) {

        ExpressionHandler handler = new ExpressionHandler();

        String expression = "A+B*C";

        System.out.println("Infix Expression: " + expression);

        System.out.println("Postfix Expression: "
                + handler.infixToPostfix(expression));
    }
}
