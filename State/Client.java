package State;

public class Client {
    public static void main(String[] args) {

        ThreadContext tc = new ThreadContext();

        System.out.println("\n--- 第一次调用start() ---");
        tc.start();

        System.out.println("\n--- 调用run()方法 ---");
        tc.run();

        System.out.println("\n--- 再次调用start()（已终止） ---");
        tc.start();
    }
}
