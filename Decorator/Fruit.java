package Decorator;

public class Fruit extends Decorating {
    public Fruit(IBirthdayCake cake) {
        super(cake);
    }

    @Override
    public String Show() {
        // 先调用被装饰对象的描述，再加上自己的装饰
        return super.Show() + PutFruit();
    }

    // 装饰者自己的方法：添加水果
    private String PutFruit() {
        return " + 新鲜水果";
    }
}
