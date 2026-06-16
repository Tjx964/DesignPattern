package Interpreter;

public class Client {
    public static void main(String[] args) {

        Context context = new Context();
        context.setValue("A", true);
        context.setValue("B", false);
        context.setValue("C", true);

        Expression expr1 = new TerminalExpression("A");
        Expression expr2 = new TerminalExpression("B");
        Expression andExpr = new AndExpression(expr1, expr2);

        Expression expr3 = new TerminalExpression("B");
        Expression expr4 = new TerminalExpression("C");
        Expression orExpr = new OrExpression(expr3, expr4);

        System.out.println("A && B 的结果：" + andExpr.interpret(context));
        System.out.println("B || C 的结果：" + orExpr.interpret(context));
    }
}