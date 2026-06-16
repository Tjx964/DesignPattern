package Facade;

// 电灯
public class Light {
    private String position;

    public Light(String position) {
        this.position = position;
    }

    public void on() {
        System.out.println(position + "灯 已打开");
    }

    public void off() {
        System.out.println(position + "灯 已关闭");
    }
}

