package Creater;

// 零件：CPU
class CPU {
    private String name;
    public CPU(String name) { this.name = name; }
    public String getName() { return name; }
}

// 零件：主板
class Mainboard {
    private String name;
    public Mainboard(String name) { this.name = name; }
    public String getName() { return name; }
}

// 零件：内存
class Memory {
    private String name;
    public Memory(String name) { this.name = name; }
    public String getName() { return name; }
}
