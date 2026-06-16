package Decorator;

public class Client {
    public static void main(String[] args) {

        IBirthdayCake basicCake = new Cake();
        System.out.println(basicCake.Show());

        IBirthdayCake creamCake = new Cream(basicCake);
        System.out.println(creamCake.Show());


        IBirthdayCake fruitCreamCake = new Fruit(creamCake);
        System.out.println(fruitCreamCake.Show());
    }
}
