package group.litfish.litfishgroupquotations.entity;

import com.google.gson.Gson;
import org.springframework.web.socket.CloseStatus;
import org.springframework.web.socket.TextMessage;
import org.springframework.web.socket.WebSocketSession;
import org.springframework.web.socket.handler.TextWebSocketHandler;

import java.io.IOException;
import java.util.concurrent.CopyOnWriteArrayList;

public class ChatWebSocketHandler extends TextWebSocketHandler {
    private final CopyOnWriteArrayList<WebSocketSession> sessions = new CopyOnWriteArrayList<>();

    @Override
    public void afterConnectionEstablished(WebSocketSession session) throws Exception {
        sessions.add(session);
        broadcast("System","New user connected");
    }

    @Override
    protected void handleTextMessage(WebSocketSession session, TextMessage message) throws Exception {
        String userName = (String)session.getAttributes().get("userName");
        Gson gson = new Gson();
        ChatMessage chatMessage = gson.fromJson(message.getPayload(), ChatMessage.class);
        if(null == userName){
            session.getAttributes().put("userName",chatMessage.getUserName());
            session.sendMessage(new TextMessage("System: You are know as " + chatMessage.getUserName()));
        }else {
            broadcast(userName,chatMessage.getContent());
        }
    }

    @Override
    public void afterConnectionClosed(WebSocketSession session, CloseStatus status) throws Exception {
        sessions.remove(session);
        String userName = (String)session.getAttributes().get("userName");
        broadcast("System",(userName != null ? userName:"A user") + "left the chat");
    }

    private void broadcast(String userName, String message) throws IOException {
        TextMessage textMessage = new TextMessage(userName + ":" + message);
        for(WebSocketSession session : sessions){
            if(session.isOpen()){
                session.sendMessage(textMessage);
            }
        }
    }
}
