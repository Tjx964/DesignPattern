package Composite;

import java.util.ArrayList;
import java.util.List;

/**
 * 容器构件：盘子，可以装多个元素（水果或其他盘子）
 */
public class Plate extends MyElement {
    private List<MyElement> list = new ArrayList<>();

    @Override
    public void eat() {

        for (MyElement element : list) {
            element.eat();
        }
    }

    @Override
    public void add(MyElement element) {
        list.add(element);
    }

    @Override
    public void remove(MyElement element) {
        list.remove(element);
    }
}
