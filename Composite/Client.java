package Composite;

public class Client {
    public static void main(String[] args) {

        MyElement apple = new Apple();
        MyElement banana = new Banana();
        MyElement pear = new Pear();


        Plate bigPlate = new Plate();
        bigPlate.add(apple);
        bigPlate.add(banana);
        bigPlate.add(pear);

        Plate smallPlate = new Plate();
        smallPlate.add(new Apple());
        smallPlate.add(new Pear());

        bigPlate.add(smallPlate);


        System.out.println("=== 吃大盘子里的所有东西 ===");
        bigPlate.eat();
    }
}
