package Creater;

/**
 * 具体建造者：入门办公电脑
 */
public class LowEndComputerBuilder extends ComputerBuilder {
    @Override
    public void buildCPU() {
        computer.setCpu(new CPU("Intel i3-12100"));
    }

    @Override
    public void buildMainboard() {
        computer.setMainboard(new Mainboard("H610 入门主板"));
    }

    @Override
    public void buildMemory() {
        computer.setMemory(new Memory("DDR4 2666MHz 8G"));
    }
}
