package Creater;

/**
 * 具体建造者：高端游戏电脑
 */
public class HighEndComputerBuilder extends ComputerBuilder {
    @Override
    public void buildCPU() {
        computer.setCpu(new CPU("Intel i9-14900K"));
    }

    @Override
    public void buildMainboard() {
        computer.setMainboard(new Mainboard("ROG Z790 主板"));
    }

    @Override
    public void buildMemory() {
        computer.setMemory(new Memory("DDR5 6400MHz 32G*2"));
    }
}
