package Interpreter;

public class TerminalExpression implements Expression {
    private String key;

    public TerminalExpression(String key) {
        this.key = key;
    }

    @Override
    public boolean interpret(Context context) {
        return context.getValue(key);
    }
}
