package Decorator;

public class Cream extends Decorating {
    public Cream(IBirthdayCake cake) {
        super(cake);
    }

    @Override
    public String Show() {
        // 先调用被装饰对象的描述，再加上自己的装饰
        return super.Show() + PutCream();
    }

    // 装饰者自己的方法：添加奶油
    private String PutCream() {
        return " + 动物奶油";
    }
}
