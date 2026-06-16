package Observer;

public class Bull implements Observer {
    @Override
    public void update(Observable o, Object arg) {
        float price = (Float) arg;
        System.out.println("多方收到通知：原油价格变为 " + price + "，看涨，加仓！");
    }
}

