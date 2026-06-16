package Mediator;

public class Client {
    public static void main(String[] args) {

        AbstractChatroom chatroom = new ChatGroup();


        Member tom = new CommonMember("Tom");
        Member jerry = new DiamondMember("Jerry");


        chatroom.register(tom);
        chatroom.register(jerry);

        System.out.println("=== 普通成员Tom发送消息给钻石成员Jerry ===");
        tom.sendText("Jerry", "你好！");
        tom.sendImage("Jerry", "pic.jpg");

        System.out.println("\n=== 钻石成员Jerry发送消息给普通成员Tom ===");
        jerry.sendText("Tom", "你好呀！");
        jerry.sendImage("Tom", "hd_pic.png");
    }
}
