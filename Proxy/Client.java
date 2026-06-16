package Proxy;

public class Client {
    public static void main(String[] args) {

        System.out.println("=== 直接加载图片 ===");
        CLocalPicShow cls = new CLocalPicShow();
        cls.ShowPic("我的好图片");

        System.out.println("\n---\n");


        System.out.println("=== 通过代理加载图片 ===");
        IShowPic proxy = new CPicProxy();
        proxy.ShowPic("AAA");
    }
}
