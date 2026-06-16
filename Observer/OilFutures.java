package Observer;

public class OilFutures extends Observable {
    private float price;

    public float getPrice() {
        return price;
    }

    public void setPrice(float price) {

        super.setChange();
        super.notifyObservers(price);
        this.price = price;
    }
}
