package Bridge;

// 小号笔
public class SmallPen extends Pen {
    @Override
    public void draw(String name) {
        String penType = "小号笔";
        color.bepaint(penType, name);
    }
}

