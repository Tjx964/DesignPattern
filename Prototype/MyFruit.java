package Prototype;

/**
 * 抽象原型：水果接口
 */
public abstract class MyFruit implements Cloneable {
    public abstract void Display();

    @Override
    public MyFruit clone() throws CloneNotSupportedException {
        return (MyFruit) super.clone();
    }
}
