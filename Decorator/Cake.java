package Decorator;

public class Cake implements IBirthdayCake {
    @Override
    public String Show() {
        return "基础生日蛋糕";
    }
}