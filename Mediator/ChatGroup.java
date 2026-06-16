package Mediator;

import java.util.HashMap;
import java.util.Map;

public class ChatGroup extends AbstractChatroom {

    private Map<String, Member> members = new HashMap<>();

    @Override
    public void register(Member member) {
        members.put(member.getName(), member);

        member.setChatroom(this);
    }

    @Override
    public void sendText(String from, String to, String message) {
        Member receiver = members.get(to);
        if (receiver != null) {
            receiver.receiveText(from, message);
        }
    }

    @Override
    public void sendImage(String from, String to, String image) {
        Member receiver = members.get(to);
        if (receiver != null) {
            receiver.receiveImage(from, image);
        }
    }
}
