package Creater;

/**
 * 最终产品：组装好的电脑
 */
public class Computer {
    private CPU cpu;
    private Mainboard mainboard;
    private Memory memory;

    // 展示电脑配置
    public void showConfig() {
        System.out.println("电脑配置：");
        System.out.println("CPU：" + cpu.getName());
        System.out.println("主板：" + mainboard.getName());
        System.out.println("内存：" + memory.getName());
    }

    // Getter & Setter
    public CPU getCpu() { return cpu; }
    public void setCpu(CPU cpu) { this.cpu = cpu; }

    public Mainboard getMainboard() { return mainboard; }
    public void setMainboard(Mainboard mainboard) { this.mainboard = mainboard; }

    public Memory getMemory() { return memory; }
    public void setMemory(Memory memory) { this.memory = memory; }
}
