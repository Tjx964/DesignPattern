package Observer;

public class Client {
    public static void main(String[] args) {

        OilFutures oil = new OilFutures();

        Observer bull = new Bull();
        Observer bear = new Bear();

        oil.addObserver(bull);
        oil.addObserver(bear);


        System.out.println("=== 原油价格上涨 ===");
        oil.setPrice(70.5f);

        System.out.println("\n=== 原油价格下跌 ===");
        oil.setPrice(65.2f);
    }
}
