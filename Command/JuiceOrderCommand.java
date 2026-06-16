package Command;


public class JuiceOrderCommand implements OrderCommand {

    private JuiceMaker maker;

    private String customerNo;
    private String juiceName;
    private String recipe;

    public JuiceOrderCommand(JuiceMaker maker, String customerNo, String juiceName, String recipe) {
        this.maker = maker;
        this.customerNo = customerNo;
        this.juiceName = juiceName;
        this.recipe = recipe;
    }

    @Override
    public void execute() {

        maker.makeJuice(customerNo, juiceName, recipe);
    }
}
