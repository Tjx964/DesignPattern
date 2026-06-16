package Adapter;


public class OldJuicer {
    public String onePort(MyFruit fruit) {
        return fruit.Get() + "果汁。";
    }
}
