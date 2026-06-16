package gongchang;

/**
 * 具体产品：TCL电视机
 */
public class TclTV implements TV {
    @Override
    public void play() {
        System.out.println("TCL电视机正在播放节目");
    }
}

