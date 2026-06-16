package Facade;

public class GeneralSwitchFacade {
    private Light[] lights = new Light[4];
    private Fan fan;
    private AirConditioner ac;
    private Television tv;

    public GeneralSwitchFacade() {
        lights[0] = new Light("客厅");
        lights[1] = new Light("卧室");
        lights[2] = new Light("厨房");
        lights[3] = new Light("卫生间");
        fan = new Fan();
        ac = new AirConditioner();
        tv = new Television();
    }

    // 一键开启所有电器
    public void on() {
        System.out.println("=== 一键开启所有电器 ===");
        for (Light light : lights) {
            light.on();
        }
        fan.on();
        ac.on();
        tv.on();
    }

    // 一键关闭所有电器
    public void off() {
        System.out.println("=== 一键关闭所有电器 ===");
        tv.off();
        ac.off();
        fan.off();
        for (Light light : lights) {
            light.off();
        }
    }
}
