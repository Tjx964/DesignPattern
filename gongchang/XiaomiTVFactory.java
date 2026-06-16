package gongchang;

/**
 * 具体工厂：小米电视机工厂
 */
public class XiaomiTVFactory implements TVFactory {
    @Override
    public TV produceTV() {
        return new XiaomiTV();
    }
}
