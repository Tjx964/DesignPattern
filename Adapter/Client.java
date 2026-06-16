package Adapter;

public class Client {
    public static void main(String[] args) {

        OldJuicer oldJuicer = new OldJuicer();

        Juicer juicer = new JuicerAdapter(oldJuicer);

        String juice = juicer.mix(new Apple(), new Banana());
        System.out.println(juice);
    }
}
