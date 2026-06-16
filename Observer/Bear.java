package Observer;


public class Bear implements Observer {
    @Override
    public void update(Observable o, Object arg) {
        float price = (Float) arg;
        System.out.println("空方收到通知：原油价格变为 " + price + "，看跌，减仓！");
    }
}
