package Creater;

public class Client {
    public static void main(String[] args) {
        Director director = new Director();

        // 1. 指挥者指挥建造高端电脑
        ComputerBuilder highBuilder = new HighEndComputerBuilder();
        Computer highEndPC = director.build(highBuilder);
        System.out.println("=== 高端游戏电脑 ===");
        highEndPC.showConfig();

        System.out.println("-------------------");

        // 2. 指挥者指挥建造入门电脑
        ComputerBuilder lowBuilder = new LowEndComputerBuilder();
        Computer lowEndPC = director.build(lowBuilder);
        System.out.println("=== 入门办公电脑 ===");
        lowEndPC.showConfig();
    }
}
