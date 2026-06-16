package Decorator;

public abstract class Decorating implements IBirthdayCake {
    // 持有被装饰的蛋糕对象
    protected IBirthdayCake cake;

    public Decorating(IBirthdayCake cake) {
        this.cake = cake;
    }

    @Override
    public String Show() {
        // 默认调用被装饰对象的Show方法
        return cake.Show();
    }
}
