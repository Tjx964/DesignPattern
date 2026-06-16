package Adapter;


public class JuicerAdapter implements Juicer {

    private OldJuicer oldJuicer;

    public JuicerAdapter(OldJuicer oldJuicer) {
        this.oldJuicer = oldJuicer;
    }

    @Override
    public String mix(MyFruit... fruits) {
        StringBuilder result = new StringBuilder("混合果汁:");

        for (MyFruit fruit : fruits) {
            result.append(oldJuicer.onePort(fruit));
        }
        return result.toString();
    }
}
