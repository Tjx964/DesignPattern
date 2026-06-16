package Bridge;

// 中号笔
public class MiddlePen extends Pen {
    @Override
    public void draw(String name) {
        String penType = "中号笔";
        color.bepaint(penType, name);
    }
}
