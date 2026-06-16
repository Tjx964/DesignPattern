package Creater;

/**
 * 指挥者：控制组装流程
 */
public class Director {
    public Computer build(ComputerBuilder builder) {
        // 按固定顺序指挥组装
        builder.buildCPU();
        builder.buildMainboard();
        builder.buildMemory();
        return builder.getComputer();
    }
}
