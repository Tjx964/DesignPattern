package Strategy;

public class Client {
    public static void main(String[] args) {

        Chef chef = new Chef();

        chef.SetCutMethod(new FruitKnife());
        chef.CutFruit("苹果");

        chef.SetCutMethod(new MultiBlade());
        chef.CutFruit("橙子");

        chef.SetCutMethod(new HoriBlade());
        chef.CutFruit("西瓜");
    }
}
