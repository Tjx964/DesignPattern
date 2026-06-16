package Bridge;

public class Client {
    public static void main(String[] args) {

        Pen smallRedPen = new SmallPen();
        smallRedPen.setColor(new Red());
        smallRedPen.draw("苹果");


        Pen middleBluePen = new MiddlePen();
        middleBluePen.setColor(new Blue());
        middleBluePen.draw("天空");


        Pen bigBlackPen = new BigPen();
        bigBlackPen.setColor(new Black());
        bigBlackPen.draw("黑板");
    }
}
