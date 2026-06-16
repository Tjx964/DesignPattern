package Mediator;

public class CommonMember extends Member {
    public CommonMember(String name) {
        super(name);
    }

    @Override
    public void sendText(String to, String message) {
        System.out.println("普通成员 " + name + " 发送文本给 " + to);
        chatroom.sendText(name, to, message);
    }

    @Override
    public void sendImage(String to, String image) {
        System.out.println("普通成员 " + name + " 发送图片给 " + to);
        chatroom.sendImage(name, to, image);
    }

    @Override
    public void receiveText(String from, String message) {
        System.out.println(from + " 发送文本给 " + name + "：" + message);
    }

    @Override
    public void receiveImage(String from, String image) {
        System.out.println(from + " 发送图片给 " + name + "：" + image);
    }
}
