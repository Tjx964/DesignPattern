package gongchang;

/**
 * 具体工厂：TCL电视机工厂
 */
public class TclTVFactory implements TVFactory {
    @Override
    public TV produceTV() {
        return new TclTV();
    }
}

