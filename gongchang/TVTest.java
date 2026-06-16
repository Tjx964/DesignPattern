package gongchang;

/**
 * 客户端测试
 */
public class TVTest {
    public static void main(String[] args) {

        TVFactory haierFactory = new HaierTVFactory();
        TV haierTV = haierFactory.produceTV();
        haierTV.play();

        TVFactory xiaomiFactory = new XiaomiTVFactory();
        TV xiaomiTV = xiaomiFactory.produceTV();
        xiaomiTV.play();

        TVFactory tclFactory = new TclTVFactory();
        TV tclTV = tclFactory.produceTV();
        tclTV.play();
    }
}
