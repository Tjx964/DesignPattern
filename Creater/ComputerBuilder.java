package Creater;

/**
 * 抽象建造者：定义组装电脑的步骤
 */
public abstract class ComputerBuilder {
    protected Computer computer = new Computer();

    public abstract void buildCPU();
    public abstract void buildMainboard();
    public abstract void buildMemory();

    // 返回最终产品
    public Computer getComputer() {
        return computer;
    }
}
