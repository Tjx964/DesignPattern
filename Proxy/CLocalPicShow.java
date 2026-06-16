package Proxy;


public class CLocalPicShow implements IShowPic {
    @Override
    public void ShowPic(String name) {

        System.out.println("准备载入图片" + name);
        try {

            for (int i = 1; i <= 3; i++) {
                Thread.sleep(300);
                System.out.println(i);
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(name + "图片调用完成！");
    }
}
