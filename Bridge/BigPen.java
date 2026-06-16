package Bridge;

// 大号笔
public class BigPen extends Pen {
    @Override
    public void draw(String name) {
        String penType = "大号笔";
        color.bepaint(penType, name);
    }
}
