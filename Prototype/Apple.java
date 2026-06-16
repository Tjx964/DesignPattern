package Prototype;

/**
 * 具体原型：苹果类
 */
public class Apple extends MyFruit {
    private String name;

    public Apple() {
        this.name = "红富士苹果";
    }

    @Override
    public void Display() {
        System.out.println("我是：" + name);
    }
}
