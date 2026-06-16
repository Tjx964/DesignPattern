package gongchang;

/**
 * 具体工厂：海尔电视机工厂
 */
public class HaierTVFactory implements TVFactory {
    @Override
    public TV produceTV() {
        return new HaierTV();
    }
}
