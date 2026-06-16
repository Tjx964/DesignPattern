package Composite;

/**
 * 抽象构件：所有元素的共同接口
 */
public abstract class MyElement {
    public abstract void eat();

    public void add(MyElement element) {
        throw new UnsupportedOperationException();
    }
    public void remove(MyElement element) {
        throw new UnsupportedOperationException();
    }
}
